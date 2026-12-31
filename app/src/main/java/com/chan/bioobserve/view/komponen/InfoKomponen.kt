package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontFamily
import com.chan.bioobserve.ui.theme.LokalDesainBaru

/** Baris label dan nilai pada halaman detail. */
@Composable
fun BarisInfo(label: String, nilai: String?) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(0.4f))
        Text(
            if (nilai.isNullOrBlank()) "-" else nilai,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(0.6f)
        )
    }
}

/** Kartu angka ringkasan. Angka tetap terikat pada nilai dari API. */
@Composable
fun KartuAngka(
    judul: String,
    nilai: String,
    modifier: Modifier = Modifier,
    ikon: ImageVector? = null,
    warna: Color = MaterialTheme.colorScheme.surface,
    ikonPainter: Painter? = null,
    padat: Boolean = false
) {
    val baru = LokalDesainBaru.current
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(if (baru) 24.dp else 16.dp),
        colors = CardDefaults.cardColors(containerColor = if (baru) MaterialTheme.colorScheme.surface else warna),
        elevation = CardDefaults.cardElevation(defaultElevation = if (baru) 2.dp else 0.dp)
    ) {
        if (baru) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(
                    horizontal = if (padat) 14.dp else 16.dp,
                    vertical = if (padat) 12.dp else 16.dp
                ),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(if (padat) 3.dp else 4.dp)
            ) {
                when {
                    ikonPainter != null -> Icon(
                        ikonPainter,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(if (padat) 20.dp else 24.dp).padding(bottom = 2.dp)
                    )
                    ikon != null -> Icon(
                        ikon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(if (padat) 20.dp else 24.dp).padding(bottom = 2.dp)
                    )
                }
                Text(
                    nilai,
                    style = MaterialTheme.typography.headlineSmall,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = if (padat) 24.sp else 26.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    judul,
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = if (padat) 12.sp else MaterialTheme.typography.bodySmall.fontSize,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        nilai,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = MaterialTheme.typography.headlineMedium.fontSize,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(judul, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
                if (ikon != null) Icon(ikon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                else if (ikonPainter != null) Icon(ikonPainter, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
