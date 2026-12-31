package com.chan.bioobserve.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val HijauGelapBaru = Color(0xFF143524)
val Lime = Color(0xFFC7F464)
val LatarBaru = Color(0xFFF6F5F0)
val PermukaanBaru = Color(0xFFFFFFFF)
val TintaBaru = Color(0xFF16201A)
val RedupBaru = Color(0xFF66736B)
val HijauLembut = Color(0xFFE3EDDF)
val LatarIsianBaru = Color(0xFFEFF3EC)
val TeksHeaderBaru = Color(0xFFC9D8CD)

/** Bernilai true pada halaman yang memakai desain baru. */
val LokalDesainBaru = staticCompositionLocalOf { false }

private val SkemaBaruTerang = lightColorScheme(
    primary = HijauGelapBaru,
    onPrimary = Color.White,
    primaryContainer = HijauLembut,
    onPrimaryContainer = HijauGelapBaru,
    secondary = Color(0xFF2E7D32),
    onSecondary = Color.White,
    secondaryContainer = HijauLembut,
    onSecondaryContainer = HijauGelapBaru,
    background = LatarBaru,
    onBackground = TintaBaru,
    surface = PermukaanBaru,
    onSurface = TintaBaru,
    surfaceVariant = LatarIsianBaru,
    onSurfaceVariant = RedupBaru,
    outline = Color(0xFFC9D0C8),
    error = Color(0xFFC62828),
    onError = Color.White
)

private val SkemaBaruGelap = darkColorScheme(
    primary = Lime,
    onPrimary = HijauGelapBaru,
    primaryContainer = Color(0xFF294C37),
    onPrimaryContainer = Color(0xFFE3EDDF),
    secondary = Color(0xFF9BCB8F),
    onSecondary = Color(0xFF173321),
    secondaryContainer = Color(0xFF294C37),
    onSecondaryContainer = Color(0xFFE3EDDF),
    background = Color(0xFF101A13),
    onBackground = Color(0xFFEAF0E8),
    surface = Color(0xFF17251B),
    onSurface = Color(0xFFEAF0E8),
    surfaceVariant = Color(0xFF2A3B2E),
    onSurfaceVariant = Color(0xFFB7C5B9),
    outline = Color(0xFF647568),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

/** Tema layar redesign. Mode gelap tetap memakai skema gelap agar kontras tidak rusak. */
@Composable
fun TemaBaru(content: @Composable () -> Unit) {
    val skema = if (isSystemInDarkTheme()) SkemaBaruGelap else SkemaBaruTerang
    CompositionLocalProvider(LokalDesainBaru provides true) {
        MaterialTheme(
            colorScheme = skema,
            typography = TipografiDesainBaru,
            shapes = BentukBioObserveBaru,
            content = content
        )
    }
}
