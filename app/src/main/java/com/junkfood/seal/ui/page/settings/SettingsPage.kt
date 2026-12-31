package com.junkfood.seal.ui.page.settings

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Audiotrack
import androidx.compose.material.icons.outlined.BugReport
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.DynamicFeed
import androidx.compose.material.icons.outlined.EnergySavingsLeaf
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.HighQuality
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LibraryMusic
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.SettingsApplications
import androidx.compose.material.icons.outlined.SignalCellular4Bar
import androidx.compose.material.icons.outlined.SignalWifi4Bar
import androidx.compose.material.icons.outlined.Terminal
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.ViewComfy
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.junkfood.seal.App
import com.junkfood.seal.R
import com.junkfood.seal.ui.common.LocalDarkTheme
import com.junkfood.seal.ui.common.Route
import com.junkfood.seal.ui.common.intState
import com.junkfood.seal.ui.component.LaqtaCard
import com.junkfood.seal.ui.component.LaqtaCardShape
import com.junkfood.seal.ui.component.LaqtaMonoText
import com.junkfood.seal.ui.component.LaqtaSectionTitle
import com.junkfood.seal.ui.component.LaqtaSettingRow
import com.junkfood.seal.ui.component.LaqtaTopBar
import com.junkfood.seal.ui.component.PreferencesHintCard
import com.junkfood.seal.util.AUDIO_DIRECTORY
import com.junkfood.seal.util.CONCURRENT
import com.junkfood.seal.util.DarkThemePreference
import com.junkfood.seal.util.EXTRACT_AUDIO
import com.junkfood.seal.util.PreferenceStrings
import com.junkfood.seal.util.PreferenceUtil
import com.junkfood.seal.util.PreferenceUtil.getBoolean
import com.junkfood.seal.util.PreferenceUtil.getInt
import com.junkfood.seal.util.PreferenceUtil.getString
import com.junkfood.seal.util.PreferenceUtil.updateBoolean
import com.junkfood.seal.util.PreferenceUtil.updateInt
import com.junkfood.seal.util.SHOW_SPONSOR_MSG
import com.junkfood.seal.util.VIDEO_DIRECTORY

@SuppressLint("BatteryLife")
@Composable
fun SettingsPage(onNavigateBack: () -> Unit, onNavigateTo: (String) -> Unit) {
    val context = LocalContext.current
    val pm = context.getSystemService(Context.POWER_SERVICE) as PowerManager
    var showBatteryHint by remember {
        mutableStateOf(
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                !pm.isIgnoringBatteryOptimizations(context.packageName)
            } else {
                false
            }
        )
    }
    val intent =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
                data = Uri.parse("package:${context.packageName}")
            }
        } else {
            Intent()
        }
    val isActivityAvailable: Boolean =
        if (Build.VERSION.SDK_INT < 23) false
        else if (Build.VERSION.SDK_INT < 33)
            context.packageManager
                .queryIntentActivities(intent, PackageManager.MATCH_ALL)
                .isNotEmpty()
        else
            context.packageManager
                .queryIntentActivities(
                    intent,
                    PackageManager.ResolveInfoFlags.of(PackageManager.MATCH_SYSTEM_ONLY.toLong()),
                )
                .isNotEmpty()

    val launcher =
        rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                showBatteryHint = !pm.isIgnoringBatteryOptimizations(context.packageName)
            }
        }

    val showSponsorMessage by SHOW_SPONSOR_MSG.intState

    LaunchedEffect(Unit) { SHOW_SPONSOR_MSG.updateInt(showSponsorMessage + 1) }

    val darkTheme = LocalDarkTheme.current

    Column(
        modifier =
            Modifier.fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
                .statusBarsPadding()
    ) {
        LaqtaTopBar(
            title = stringResource(R.string.settings),
            showBrand = true,
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                item {
                    AnimatedVisibility(
                        visible = showBatteryHint && isActivityAvailable,
                        exit = shrinkVertically() + fadeOut(),
                    ) {
                        PreferencesHintCard(
                            title = stringResource(R.string.battery_configuration),
                            icon = Icons.Outlined.EnergySavingsLeaf,
                            description = stringResource(R.string.battery_configuration_desc),
                        ) {
                            launcher.launch(intent)
                            showBatteryHint =
                                !pm.isIgnoringBatteryOptimizations(context.packageName)
                        }
                    }
                }
            }

            // Group 1: Quality & formats
            item {
                SettingsGroup(title = stringResource(R.string.settings_group_quality)) {
                    LaqtaSettingRow(
                        title = stringResource(R.string.default_video_quality),
                        icon = Icons.Outlined.HighQuality,
                        iconTint = MaterialTheme.colorScheme.primary,
                        trailing = {
                            TrailingValue(
                                text = PreferenceStrings.getVideoResolutionDesc(),
                                color = MaterialTheme.colorScheme.primary,
                            )
                        },
                        onClick = { onNavigateTo(Route.DOWNLOAD_FORMAT) },
                    )
                    SettingsDivider()
                    LaqtaSettingRow(
                        title = stringResource(R.string.default_video_container),
                        icon = Icons.Outlined.Movie,
                        trailing = { TrailingValue(text = "MP4") },
                        onClick = { onNavigateTo(Route.DOWNLOAD_FORMAT) },
                    )
                    SettingsDivider()
                    LaqtaSettingRow(
                        title = stringResource(R.string.default_audio_format),
                        icon = Icons.Outlined.Audiotrack,
                        iconTint = MaterialTheme.colorScheme.secondary,
                        trailing = {
                            TrailingValue(
                                text =
                                    PreferenceStrings.getAudioFormatDesc() +
                                        " • " +
                                        PreferenceStrings.getAudioQualityDesc()
                            )
                        },
                        onClick = { onNavigateTo(Route.DOWNLOAD_FORMAT) },
                    )
                }
            }

            // Group 2: Downloads & storage
            item {
                var concurrent by remember {
                    mutableIntStateOf(CONCURRENT.getInt().coerceIn(1, 3))
                }
                SettingsGroup(title = stringResource(R.string.download_and_storage)) {
                    LaqtaSettingRow(
                        title = stringResource(R.string.concurrent_downloads),
                        icon = Icons.Outlined.DynamicFeed,
                        trailing = {
                            Row(
                                modifier =
                                    Modifier.clip(RoundedCornerShape(12.dp))
                                        .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                                        .border(
                                            1.dp,
                                            MaterialTheme.colorScheme.outlineVariant,
                                            RoundedCornerShape(12.dp),
                                        )
                                        .padding(2.dp),
                                horizontalArrangement = Arrangement.spacedBy(2.dp),
                            ) {
                                listOf(1, 2, 3).forEach { n ->
                                    val selected = concurrent == n
                                    Box(
                                        modifier =
                                            Modifier.size(width = 32.dp, height = 28.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(
                                                    if (selected)
                                                        MaterialTheme.colorScheme.primary
                                                    else
                                                        MaterialTheme.colorScheme.surfaceContainerHigh
                                                )
                                                .clickable {
                                                    concurrent = n
                                                    CONCURRENT.updateInt(n)
                                                },
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = n.toString(),
                                            style =
                                                MaterialTheme.typography.labelMedium.copy(
                                                    fontWeight =
                                                        if (selected) FontWeight.Bold
                                                        else FontWeight.Medium
                                                ),
                                            color =
                                                if (selected)
                                                    MaterialTheme.colorScheme.onPrimary
                                                else MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                }
                            }
                        },
                    )
                    SettingsDivider()
                    val videoPath =
                        remember {
                            VIDEO_DIRECTORY.getString().trim().trimEnd('/').substringAfterLast("/")
                                .ifBlank { "Movies/Laqta" }
                        }
                    LaqtaSettingRow(
                        title = stringResource(R.string.video_save_folder),
                        icon = Icons.Outlined.Folder,
                        subtitle = videoPath,
                        subtitleMono = true,
                        trailing = {
                            Icon(
                                imageVector = Icons.Outlined.ChevronLeft,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.outline,
                                modifier = Modifier.size(18.dp),
                            )
                        },
                        onClick = { onNavigateTo(Route.DOWNLOAD_DIRECTORY) },
                    )
                    SettingsDivider()
                    val audioPath =
                        remember {
                            AUDIO_DIRECTORY.getString().trim().trimEnd('/').substringAfterLast("/")
                                .ifBlank { "Music/Laqta" }
                        }
                    LaqtaSettingRow(
                        title = stringResource(R.string.audio_save_folder),
                        icon = Icons.Outlined.LibraryMusic,
                        subtitle = audioPath,
                        subtitleMono = true,
                        trailing = {
                            Icon(
                                imageVector = Icons.Outlined.ChevronLeft,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.outline,
                                modifier = Modifier.size(18.dp),
                            )
                        },
                        onClick = { onNavigateTo(Route.DOWNLOAD_DIRECTORY) },
                    )
                }
            }

            // Group 3: Appearance
            item {
                SettingsGroup(title = stringResource(R.string.appearance)) {
                    Row(
                        modifier =
                            Modifier.fillMaxWidth()
                                .padding(12.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.outlineVariant,
                                    RoundedCornerShape(12.dp),
                                )
                                .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        data class ThemeChoice(
                            val label: Int,
                            val value: Int,
                            val selected: Boolean,
                        )
                        val choices =
                            listOf(
                                ThemeChoice(
                                    R.string.theme_dark,
                                    DarkThemePreference.ON,
                                    darkTheme.darkThemeValue == DarkThemePreference.ON,
                                ),
                                ThemeChoice(
                                    R.string.theme_light,
                                    DarkThemePreference.OFF,
                                    darkTheme.darkThemeValue == DarkThemePreference.OFF,
                                ),
                                ThemeChoice(
                                    R.string.theme_dynamic,
                                    DarkThemePreference.FOLLOW_SYSTEM,
                                    darkTheme.darkThemeValue ==
                                        DarkThemePreference.FOLLOW_SYSTEM,
                                ),
                            )
                        choices.forEach { choice ->
                            Box(
                                modifier =
                                    Modifier.weight(1f)
                                        .height(32.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(
                                            if (choice.selected)
                                                MaterialTheme.colorScheme.primary
                                            else
                                                MaterialTheme.colorScheme.surfaceContainerHigh
                                        )
                                        .clickable {
                                            PreferenceUtil.modifyDarkThemePreference(choice.value)
                                        },
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = stringResource(choice.label),
                                    style =
                                        MaterialTheme.typography.labelMedium.copy(
                                            fontWeight =
                                                if (choice.selected) FontWeight.Bold
                                                else FontWeight.Medium
                                        ),
                                    color =
                                        if (choice.selected)
                                            MaterialTheme.colorScheme.onPrimary
                                        else MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }

            // Group 4: Engine
            item {
                SettingsGroup(title = stringResource(R.string.engine)) {
                    LaqtaSettingRow(
                        modifier = Modifier.padding(vertical = 4.dp),
                        title = stringResource(R.string.update_ytdlp_engine),
                        subtitle = "yt-dlp • " + stringResource(R.string.status_ready),
                        icon = Icons.Outlined.Terminal,
                        iconTint = MaterialTheme.colorScheme.secondary,
                        trailing = {
                            Box(
                                modifier =
                                    Modifier.clip(RoundedCornerShape(12.dp))
                                        .background(MaterialTheme.colorScheme.secondaryContainer)
                                        .border(
                                            1.dp,
                                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f),
                                            RoundedCornerShape(12.dp),
                                        )
                                        .clickable {
                                            onNavigateTo(Route.GENERAL_DOWNLOAD_PREFERENCES)
                                        }
                                        .padding(horizontal = 12.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.check),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                )
                            }
                        },
                        onClick = { onNavigateTo(Route.GENERAL_DOWNLOAD_PREFERENCES) },
                    )
                }
            }

            // Partner / sponsor banner
            if (!showBatteryHint && showSponsorMessage > 30)
                item {
                    PreferencesHintCard(
                        title = stringResource(id = R.string.sponsor),
                        icon = Icons.Outlined.VolunteerActivism,
                        description = stringResource(id = R.string.sponsor_desc),
                    ) {
                        onNavigateTo(Route.DONATE)
                    }
                }

            // Group 5: More settings (all existing destinations remain reachable)
            item {
                SettingsGroup(title = stringResource(R.string.more_settings)) {
                    SettingsNavRow(
                        title = stringResource(id = R.string.general_settings),
                        description = stringResource(id = R.string.general_settings_desc),
                        icon = Icons.Outlined.SettingsApplications,
                        onClick = { onNavigateTo(Route.GENERAL_DOWNLOAD_PREFERENCES) },
                    )
                    SettingsDivider()
                    SettingsNavRow(
                        title = stringResource(id = R.string.download_directory),
                        description = stringResource(id = R.string.download_directory_desc),
                        icon = Icons.Outlined.Folder,
                        onClick = { onNavigateTo(Route.DOWNLOAD_DIRECTORY) },
                    )
                    SettingsDivider()
                    SettingsNavRow(
                        title = stringResource(id = R.string.format),
                        description = stringResource(id = R.string.format_settings_desc),
                        icon =
                            if (EXTRACT_AUDIO.getBoolean()) Icons.Outlined.Audiotrack
                            else Icons.Outlined.Movie,
                        onClick = { onNavigateTo(Route.DOWNLOAD_FORMAT) },
                    )
                    SettingsDivider()
                    SettingsNavRow(
                        title = stringResource(id = R.string.network),
                        description = stringResource(id = R.string.network_settings_desc),
                        icon =
                            if (App.connectivityManager.isActiveNetworkMetered)
                                Icons.Outlined.SignalCellular4Bar
                            else Icons.Outlined.SignalWifi4Bar,
                        onClick = { onNavigateTo(Route.NETWORK_PREFERENCES) },
                    )
                    SettingsDivider()
                    SettingsNavRow(
                        title = stringResource(id = R.string.custom_command),
                        description = stringResource(id = R.string.custom_command_desc),
                        icon = Icons.Outlined.Terminal,
                        onClick = { onNavigateTo(Route.TEMPLATE) },
                    )
                    SettingsDivider()
                    SettingsNavRow(
                        title = stringResource(id = R.string.look_and_feel),
                        description = stringResource(id = R.string.display_settings),
                        icon = Icons.Outlined.Palette,
                        onClick = { onNavigateTo(Route.APPEARANCE) },
                    )
                    SettingsDivider()
                    SettingsNavRow(
                        title = stringResource(id = R.string.interface_and_interaction),
                        description = stringResource(id = R.string.settings_before_download),
                        icon = Icons.Outlined.ViewComfy,
                        onClick = { onNavigateTo(Route.INTERACTION) },
                    )
                    SettingsDivider()
                    SettingsNavRow(
                        title = stringResource(id = R.string.trouble_shooting),
                        description = stringResource(id = R.string.trouble_shooting_desc),
                        icon = Icons.Outlined.BugReport,
                        onClick = { onNavigateTo(Route.TROUBLESHOOTING) },
                    )
                    SettingsDivider()
                    SettingsNavRow(
                        title = stringResource(id = R.string.about),
                        description = stringResource(id = R.string.about_page),
                        icon = Icons.Outlined.Info,
                        onClick = { onNavigateTo(Route.ABOUT) },
                    )
                }
            }

            // Clean footer signature
            item {
                Text(
                    text = stringResource(R.string.developer_signature),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
private fun SettingsGroup(
    title: String,
    content: @Composable () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        LaqtaSectionTitle(text = title, modifier = Modifier.padding(horizontal = 4.dp))
        LaqtaCard(modifier = Modifier.fillMaxWidth(), shape = LaqtaCardShape) {
            Column(modifier = Modifier.fillMaxWidth()) { content() }
        }
    }
}

@Composable
private fun SettingsDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        thickness = 1.dp,
        color = MaterialTheme.colorScheme.outlineVariant,
    )
}

@Composable
private fun TrailingValue(
    text: String,
    color: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurfaceVariant,
) {
    LaqtaMonoText(text = text, color = color)
}

@Composable
private fun SettingsNavRow(
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
) {
    LaqtaSettingRow(
        title = title,
        subtitle = description,
        icon = icon,
        trailing = {
            Icon(
                imageVector = Icons.Outlined.ChevronLeft,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.outline,
                modifier = Modifier.size(18.dp),
            )
        },
        onClick = onClick,
    )
}
