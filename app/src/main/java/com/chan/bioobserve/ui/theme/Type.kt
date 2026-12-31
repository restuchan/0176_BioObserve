package com.chan.bioobserve.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// FontFamily platform menjadi fallback hingga berkas Fraunces dan Plus Jakarta Sans
// dari Google Fonts ditambahkan ke res/font oleh pemilik proyek.
private val SansBioObserve = FontFamily.SansSerif
private val SerifBioObserve = FontFamily.Serif

/** Tipografi untuk layar redesign. Ukuran mengikuti panduan desain BioObserve. */
val TipografiDesainBaru = Typography(
    displayLarge = TextStyle(fontFamily = SansBioObserve, fontWeight = FontWeight.Bold, fontSize = 64.sp, lineHeight = 72.sp),
    displayMedium = TextStyle(fontFamily = SansBioObserve, fontWeight = FontWeight.Bold, fontSize = 48.sp, lineHeight = 56.sp),
    headlineLarge = TextStyle(fontFamily = SerifBioObserve, fontWeight = FontWeight.SemiBold, fontSize = 26.sp, lineHeight = 32.sp),
    headlineMedium = TextStyle(fontFamily = SerifBioObserve, fontWeight = FontWeight.SemiBold, fontSize = 22.sp, lineHeight = 28.sp),
    headlineSmall = TextStyle(fontFamily = SerifBioObserve, fontWeight = FontWeight.SemiBold, fontSize = 19.sp, lineHeight = 25.sp),
    titleLarge = TextStyle(fontFamily = SerifBioObserve, fontWeight = FontWeight.SemiBold, fontSize = 25.sp, lineHeight = 31.sp),
    titleMedium = TextStyle(fontFamily = SerifBioObserve, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, lineHeight = 23.sp),
    titleSmall = TextStyle(fontFamily = SerifBioObserve, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 20.sp),
    bodyLarge = TextStyle(fontFamily = SansBioObserve, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 21.sp),
    bodyMedium = TextStyle(fontFamily = SansBioObserve, fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 19.sp),
    bodySmall = TextStyle(fontFamily = SansBioObserve, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 17.sp),
    labelLarge = TextStyle(fontFamily = SansBioObserve, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, lineHeight = 18.sp),
    labelMedium = TextStyle(fontFamily = SansBioObserve, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
    labelSmall = TextStyle(fontFamily = SansBioObserve, fontWeight = FontWeight.Medium, fontSize = 11.sp, lineHeight = 15.sp)
)

// Tipografi lama dipertahankan untuk layar Splash, Login, Register, dan Profil.
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)
