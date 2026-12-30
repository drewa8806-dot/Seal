package com.junkfood.seal.util

import java.util.concurrent.CompletableFuture
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit

/**
 * Small metadata cache with in-flight request deduplication. It prevents repeated yt-dlp info
 * extractions for the same normalized URL during rapid bursts.
 */
object MetadataCache {
    private const val TTL_MS = 10 * 60 * 1000L
    private const val WAIT_SECONDS = 45L

    private data class Entry(val value: VideoInfo, val timestamp: Long)

    private val cache = ConcurrentHashMap<String, Entry>()
    private val inFlight = ConcurrentHashMap<String, CompletableFuture<VideoInfo>>()

    fun getOrFetch(key: String, fetch: () -> Result<VideoInfo>): Result<VideoInfo> {
        val now = System.currentTimeMillis()
        cache[key]?.let { entry ->
            if (now - entry.timestamp < TTL_MS) return Result.success(entry.value)
            cache.remove(key, entry)
        }

        val newFuture = CompletableFuture<VideoInfo>()
        val existing = inFlight.putIfAbsent(key, newFuture)
        if (existing != null) {
            return try {
                Result.success(existing.get(WAIT_SECONDS, TimeUnit.SECONDS))
            } catch (t: Throwable) {
                Result.failure(t.cause ?: t)
            }
        }

        val result =
            try {
                fetch()
            } catch (t: Throwable) {
                Result.failure(t)
            }
        result
            .onSuccess {
                cache[key] = Entry(it, System.currentTimeMillis())
                newFuture.complete(it)
            }
            .onFailure { newFuture.completeExceptionally(it) }
        inFlight.remove(key, newFuture)
        return result
    }
}
