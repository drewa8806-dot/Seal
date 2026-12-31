package com.junkfood.seal.ui.page.downloadv2

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ContentPaste
import androidx.compose.material.icons.outlined.ContentPasteGo
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.ManageSearch
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.SmartDisplay
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.junkfood.seal.R
import com.junkfood.seal.ui.component.LaqtaBrandMark
import com.junkfood.seal.ui.component.LaqtaCard
import com.junkfood.seal.ui.component.LaqtaChip
import com.junkfood.seal.ui.component.LaqtaMonoText
import com.junkfood.seal.ui.component.LaqtaPrimaryButton
import com.junkfood.seal.ui.component.LaqtaSectionTitle
import com.junkfood.seal.ui.theme.LaqtaMonoFamily
import com.junkfood.seal.ui.theme.LaqtaShapeDefault
import com.junkfood.seal.ui.theme.LaqtaShapeLg
import com.junkfood.seal.ui.theme.LaqtaShapeMd
import com.junkfood.seal.util.DarkThemePreference
import com.junkfood.seal.util.PreferenceUtil
import com.junkfood.seal.util.findURLsFromString
import com.junkfood.seal.util.isRateLimitError
import com.junkfood.seal.util.makeToast

/**
 * Laqta home screen — faithful implementation of the Stitch `home.html` hierarchy:
 * brand header, smart clipboard banner, URL input + amber CTA, supported platforms and quick
 * presets. The analyze action forwards straight into the existing download sheet workflow.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LaqtaHomePage(
    modifier: Modifier = Modifier,
    onAnalyzeUrl: (String) -> Unit,
    onThemeToggle: () -> Unit = {},
) {
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current
    var url by remember { mutableStateOf("") }
    var clipboardUrl by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        val text = clipboardManager.getText()?.text.orEmpty()
        clipboardUrl = findURLsFromString(text, firstMatchOnly = true).firstOrNull()
    }

    fun analyze() {
        val target = url.trim()
        if (target.isBlank() || findURLsFromString(target).isEmpty()) {
            context.makeToast(R.string.no_url_hint)
        } else {
            onAnalyzeUrl(target)
        }
    }

    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 84.dp)
    ) {
        // Top App Bar
        Row(
            modifier =
                Modifier.fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LaqtaBrandMark()
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.laqta_brand),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
            )
            IconButton(
                onClick = onThemeToggle,
                modifier =
                    Modifier.size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceContainer)
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape),
            ) {
                Icon(
                    imageVector = Icons.Outlined.DarkMode,
                    contentDescription = stringResource(R.string.toggle_theme),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
            }
        }

        Column(
            modifier =
                Modifier.fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(top = 4.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            // Smart Clipboard Detection Banner
            clipboardUrl?.let { detected ->
                LaqtaCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = LaqtaShapeMd,
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier =
                                Modifier.size(40.dp)
                                    .clip(LaqtaShapeDefault)
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentPasteGo,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.clipboard_detected),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            LaqtaMonoText(
                                text = detected,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Box(
                            modifier =
                                Modifier.clip(LaqtaShapeDefault)
                                    .background(MaterialTheme.colorScheme.primaryContainer)
                                    .border(
                                        1.dp,
                                        MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                                        LaqtaShapeDefault,
                                    )
                                    .clickable {
                                        url = detected
                                        onAnalyzeUrl(detected)
                                    }
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.inspect_link),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                    }
                }
            }

            // URL Input & Primary CTA
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.enter_media_url),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Row(
                        modifier =
                            Modifier.fillMaxWidth()
                                .clip(LaqtaShapeLg)
                                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.outlineVariant,
                                    LaqtaShapeLg,
                                )
                                .padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(
                            onClick = {
                                val pasted = clipboardManager.getText()?.text.orEmpty()
                                url =
                                    findURLsFromString(pasted, firstMatchOnly = true)
                                        .firstOrNull() ?: pasted
                            },
                            modifier = Modifier.size(36.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentPaste,
                                contentDescription = stringResource(R.string.paste_from_clipboard),
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Box(
                            modifier = Modifier.weight(1f).padding(horizontal = 4.dp, vertical = 12.dp)
                        ) {
                            if (url.isEmpty()) {
                                Text(
                                    text = stringResource(R.string.url_placeholder),
                                    style =
                                        TextStyle(
                                            fontFamily = LaqtaMonoFamily,
                                            fontSize = 13.sp,
                                        ),
                                    color = MaterialTheme.colorScheme.outline,
                                )
                            }
                            BasicTextField(
                                value = url,
                                onValueChange = { url = it },
                                singleLine = true,
                                textStyle =
                                    TextStyle(
                                        fontFamily = LaqtaMonoFamily,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    ),
                                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                                keyboardOptions =
                                    KeyboardOptions(keyboardType = KeyboardType.Uri),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        if (url.isNotEmpty()) {
                            IconButton(
                                onClick = { url = "" },
                                modifier = Modifier.size(32.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = stringResource(R.string.clear_url),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                    }
                }

                LaqtaPrimaryButton(
                    text = stringResource(R.string.analyze_url),
                    icon = Icons.Outlined.ManageSearch,
                    onClick = { analyze() },
                )
            }

            // Supported Platforms
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LaqtaSectionTitle(text = stringResource(R.string.supported_platforms))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    listOf(
                            "YouTube",
                            "TikTok",
                            "Instagram",
                            "X",
                            "Facebook",
                            "Reddit",
                            "SoundCloud",
                            "Vimeo",
                        )
                        .forEach { platform ->
                            Box(
                                modifier =
                                    Modifier.clip(LaqtaShapeMd)
                                        .background(MaterialTheme.colorScheme.surfaceContainer)
                                        .border(
                                            1.dp,
                                            MaterialTheme.colorScheme.outlineVariant,
                                            LaqtaShapeMd,
                                        )
                                        .padding(horizontal = 12.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = platform,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                }
            }

            // Quick Presets
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LaqtaSectionTitle(text = stringResource(R.string.quick_presets))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    LaqtaChip(
                        text = stringResource(R.string.preset_video_1080p),
                        icon = Icons.Outlined.Movie,
                        selected = true,
                        onClick = { url.takeIf { it.isNotBlank() }?.let(onAnalyzeUrl) ?: analyze() },
                    )
                    LaqtaChip(
                        text = stringResource(R.string.preset_video_720p),
                        icon = Icons.Outlined.SmartDisplay,
                        onClick = { url.takeIf { it.isNotBlank() }?.let(onAnalyzeUrl) ?: analyze() },
                    )
                    LaqtaChip(
                        text = stringResource(R.string.preset_audio_mp3),
                        icon = Icons.Outlined.MusicNote,
                        iconTint = MaterialTheme.colorScheme.secondary,
                        onClick = { url.takeIf { it.isNotBlank() }?.let(onAnalyzeUrl) ?: analyze() },
                    )
                    LaqtaChip(
                        text = stringResource(R.string.preset_audio_flac),
                        icon = Icons.Outlined.GraphicEq,
                        iconTint = MaterialTheme.colorScheme.secondary,
                        onClick = { url.takeIf { it.isNotBlank() }?.let(onAnalyzeUrl) ?: analyze() },
                    )
                }
            }
        }
    }
}
