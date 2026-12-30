package com.chan.bioobserve.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val SkemaTerang = lightColorScheme(
    primary = HijauUtama,
    onPrimary = Color.White,
    primaryContainer = HijauKontainer,
    onPrimaryContainer = Color(0xFF0B3D12),
    secondary = Color(0xFF4E6B52),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD0E8D2),
    onSecondaryContainer = Color(0xFF0E2A12),
    tertiary = CoklatTanah,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF1DFD7),
    onTertiaryContainer = Color(0xFF2E1B14),
    background = KrimLatar,
    onBackground = Color(0xFF181D17),
    surface = Color.White,
    onSurface = Color(0xFF181D17),
    surfaceVariant = Color(0xFFDDE5DA),
    onSurfaceVariant = Color(0xFF414941),
    outline = Color(0xFF727971)
)

private val SkemaGelap = darkColorScheme(
    primary = HijauUtamaGelap,
    onPrimary = Color(0xFF0B3D12),
    primaryContainer = HijauKontainerGelap,
    onPrimaryContainer = HijauKontainer,
    secondary = Color(0xFFB4CCB6),
    onSecondary = Color(0xFF203524),
    secondaryContainer = Color(0xFF364B3A),
    onSecondaryContainer = Color(0xFFD0E8D2),
    tertiary = Color(0xFFD7C0B6),
    onTertiary = Color(0xFF3D2D26),
    background = LatarGelap,
    onBackground = Color(0xFFE0E4DC),
    surface = PermukaanGelap,
    onSurface = Color(0xFFE0E4DC),
    surfaceVariant = Color(0xFF414941),
    onSurfaceVariant = Color(0xFFC1C9BE),
    outline = Color(0xFF8B938A)
)

private val BentukBioObserve = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(22.dp)
)

/** Tema BioObserve: hijau alam. Warna dinamis dimatikan agar identitas warna aplikasi konsisten. */
@Composable
fun BioObserveTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) SkemaGelap else SkemaTerang,
        typography = Typography,
        shapes = BentukBioObserve,
        content = content
    )
}
