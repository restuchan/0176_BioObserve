package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.chan.bioobserve.ui.theme.HijauGelapBaru
import com.chan.bioobserve.ui.theme.Lime
import com.chan.bioobserve.ui.theme.LokalDesainBaru

/** Ubin pintasan. Kedua overload menerima ikon Material atau vector drawable lokal. */
@Composable
fun UbinAksi(judul: String, ikon: ImageVector, onClick: () -> Unit, modifier: Modifier = Modifier) {
    UbinAksiIsi(judul, onClick, modifier) { baru ->
        Icon(ikon, contentDescription = null, tint = if (baru) Lime else MaterialTheme.colorScheme.primary, modifier = Modifier.size(if (baru) 27.dp else 24.dp))
    }
}

@Composable
fun UbinAksi(judul: String, ikon: Painter, onClick: () -> Unit, modifier: Modifier = Modifier) {
    UbinAksiIsi(judul, onClick, modifier) { baru ->
        Icon(ikon, contentDescription = null, tint = if (baru) Lime else MaterialTheme.colorScheme.primary, modifier = Modifier.size(if (baru) 27.dp else 24.dp))
    }
}

@Composable
private fun UbinAksiIsi(
    judul: String,
    onClick: () -> Unit,
    modifier: Modifier,
    isiIkon: @Composable (Boolean) -> Unit
) {
    val baru = LokalDesainBaru.current
    Card(
        shape = RoundedCornerShape(if (baru) 24.dp else 16.dp),
        modifier = modifier.clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (baru) 2.dp else 0.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(if (baru) 48.dp else 28.dp)
                    .clip(if (baru) RoundedCornerShape(18.dp) else RoundedCornerShape(8.dp))
                    .background(if (baru) HijauGelapBaru else MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                isiIkon(baru)
            }
            Spacer(Modifier.size(if (baru) 8.dp else 6.dp))
            Text(
                judul,
                style = MaterialTheme.typography.labelLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
