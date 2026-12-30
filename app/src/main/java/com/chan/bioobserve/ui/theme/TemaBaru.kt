package com.chan.bioobserve.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val HijauGelapBaru = Color(0xFF143524)
val Lime = Color(0xFFC7F464)
val HijauLembut = Color(0xFFE4ECE2)

/** Bernilai true pada halaman yang memakai desain baru. */
val LokalDesainBaru = staticCompositionLocalOf { false }

private val SkemaBaru = lightColorScheme(
    primary = HijauGelapBaru,
    onPrimary = Color.White,
    primaryContainer = HijauLembut,
    onPrimaryContainer = HijauGelapBaru,
    secondaryContainer = HijauLembut,
    onSecondaryContainer = HijauGelapBaru,
    background = Color(0xFFF6F5F0),
    onBackground = Color(0xFF16201A),
    surface = Color.White,
    onSurface = Color(0xFF16201A),
    surfaceVariant = HijauLembut,
    onSurfaceVariant = Color(0xFF6B736D),
    surfaceContainer = Color.White,
    surfaceContainerHigh = Color.White,
    surfaceContainerHighest = Color.White,
    outline = Color(0xFFC9CFC8)
)

/** Tema desain baru (mode terang, sesuai mockup). */
@Composable
fun TemaBaru(content: @Composable () -> Unit) {
    CompositionLocalProvider(LokalDesainBaru provides true) {
        MaterialTheme(
            colorScheme = SkemaBaru,
            typography = MaterialTheme.typography,
            shapes = MaterialTheme.shapes,
            content = content
        )
    }
}
