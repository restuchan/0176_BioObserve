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
import com.chan.bioobserve.ui.theme.LokalDesainBaru
import com.chan.bioobserve.ui.theme.WarnaKonservasi
import com.chan.bioobserve.ui.theme.WarnaStatus

/** Label kapsul berwarna. */
@Composable
fun LabelKecil(teks: String, warna: Color, modifier: Modifier = Modifier, warnaTeks: Color = Color.White) {
    Text(
        text = teks,
        color = warnaTeks,
        style = MaterialTheme.typography.labelMedium,
        modifier = modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

/** Label berwarna untuk status validasi: menunggu, valid, atau ditolak. */
@Composable
fun LencanaStatus(status: String, modifier: Modifier = Modifier) {
    val warna = WarnaStatus.untuk(status)
    val latar = if (LokalDesainBaru.current) warna.copy(alpha = 0.10f) else warna
    val teks = if (LokalDesainBaru.current) warna else Color.White
    LabelKecil(status.replaceFirstChar { it.uppercase() }, latar, modifier, teks)
}

/** Label status konservasi IUCN. Selalu tampilkan singkatan kode dari API. */
@Composable
fun LencanaKonservasi(kode: String, modifier: Modifier = Modifier) {
    if (LokalDesainBaru.current) {
        LabelKecil(kode.uppercase(), WarnaKonservasi.latar(kode), modifier, WarnaKonservasi.teks(kode))
    } else {
        LabelKecil(kode.uppercase(), WarnaKonservasi.teks(kode), modifier)
    }
}
