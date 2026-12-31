@file:OptIn(ExperimentalTextApi::class)

package com.junkfood.seal.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.sp
import com.junkfood.seal.R

/** Cairo — headlines, screen titles and primary action labels. */
val LaqtaHeadlineFamily =
    FontFamily(
        Font(R.font.cairo, FontWeight.Normal),
        Font(R.font.cairo, FontWeight.Medium),
        Font(R.font.cairo, FontWeight.SemiBold),
        Font(R.font.cairo, FontWeight.Bold),
    )

/** IBM Plex Sans Arabic — body copy, metadata and settings descriptions. */
val LaqtaBodyFamily =
    FontFamily(
        Font(R.font.ibm_plex_sans_arabic_regular, FontWeight.Normal),
        Font(R.font.ibm_plex_sans_arabic_regular, FontWeight.Medium),
        Font(R.font.ibm_plex_sans_arabic_semibold, FontWeight.SemiBold),
        Font(R.font.ibm_plex_sans_arabic_semibold, FontWeight.Bold),
    )

/** Source Code Pro — URLs, file paths and technical readouts. */
val LaqtaMonoFamily =
    FontFamily(
        Font(R.font.source_code_pro, FontWeight.Normal),
        Font(R.font.source_code_pro, FontWeight.Medium),
    )

val Typography =
    Typography(
        displayLarge =
            TextStyle(
                fontFamily = LaqtaHeadlineFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 57.sp,
                lineHeight = 64.sp,
            ).applyLinebreak(),
        displayMedium =
            TextStyle(
                fontFamily = LaqtaHeadlineFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 45.sp,
                lineHeight = 52.sp,
            ).applyLinebreak(),
        displaySmall =
            TextStyle(
                fontFamily = LaqtaHeadlineFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 36.sp,
                lineHeight = 44.sp,
            ).applyLinebreak(),
        headlineLarge =
            TextStyle(
                fontFamily = LaqtaHeadlineFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
                lineHeight = 36.sp,
            ).applyLinebreak(),
        headlineMedium =
            TextStyle(
                fontFamily = LaqtaHeadlineFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                lineHeight = 30.sp,
            ).applyLinebreak(),
        headlineSmall =
            TextStyle(
                fontFamily = LaqtaHeadlineFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                lineHeight = 26.sp,
            ).applyLinebreak(),
        titleLarge =
            TextStyle(
                fontFamily = LaqtaHeadlineFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                lineHeight = 26.sp,
            ).applyTextDirection(),
        titleMedium =
            TextStyle(
                fontFamily = LaqtaHeadlineFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                lineHeight = 24.sp,
            ).applyTextDirection(),
        titleSmall =
            TextStyle(
                fontFamily = LaqtaHeadlineFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
            ).applyTextDirection(),
        bodyLarge =
            TextStyle(
                fontFamily = LaqtaBodyFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 15.sp,
                lineHeight = 24.sp,
            ).applyLinebreak(),
        bodyMedium =
            TextStyle(
                fontFamily = LaqtaBodyFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 13.sp,
                lineHeight = 20.sp,
            ).applyLinebreak(),
        bodySmall =
            TextStyle(
                fontFamily = LaqtaBodyFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                lineHeight = 18.sp,
            ).applyLinebreak(),
        labelLarge =
            TextStyle(
                fontFamily = LaqtaHeadlineFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
            ).applyTextDirection(),
        labelMedium =
            TextStyle(
                fontFamily = LaqtaBodyFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                lineHeight = 16.sp,
            ).applyTextDirection(),
        labelSmall =
            TextStyle(
                fontFamily = LaqtaBodyFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 12.sp,
                lineHeight = 14.sp,
            ).applyTextDirection(),
    )

private fun TextStyle.applyLinebreak(): TextStyle = this.copy(lineBreak = LineBreak.Paragraph)

private fun TextStyle.applyTextDirection(): TextStyle =
    this.copy(textDirection = TextDirection.Content)
