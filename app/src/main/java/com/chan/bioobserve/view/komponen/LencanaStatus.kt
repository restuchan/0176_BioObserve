package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.chan.bioobserve.ui.theme.WarnaStatus
import com.chan.bioobserve.ui.theme.warnaKonservasi

/** Label kapsul berwarna. */
@Composable
fun LabelKecil(teks: String, warna: Color, modifier: Modifier = Modifier, warnaTeks: Color = Color.White) {
    Text(
        text = teks,
        color = warnaTeks,
        style = MaterialTheme.typography.labelMedium,
        modifier = modifier
            .background(warna, RoundedCornerShape(12.dp))
            .padding(horizontal = 10.dp, vertical = 3.dp)
    )
}

/** Label berwarna untuk status validasi: menunggu, valid, atau ditolak. */
@Composable
fun LencanaStatus(status: String, modifier: Modifier = Modifier) {
    LabelKecil(status.replaceFirstChar { it.uppercase() }, WarnaStatus.untuk(status), modifier)
}

/** Label status konservasi IUCN (LC, NT, VU, EN, CR, ...), warnanya mengikuti tingkat keterancaman. */
@Composable
fun LencanaKonservasi(kode: String, modifier: Modifier = Modifier) {
    LabelKecil(kode, warnaKonservasi(kode), modifier)
}
