package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.chan.bioobserve.modeldata.Observasi
import com.chan.bioobserve.ui.theme.WarnaStatus
import com.chan.bioobserve.util.tampilTanggal

/** Kartu observasi: garis warna di kiri menunjukkan status validasi. */
@Composable
fun KartuObservasi(
    observasi: Observasi,
    tampilPengamat: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                FotoUrl(observasi.fotoUtama, modifier = Modifier.size(76.dp))
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(observasi.namaLokal, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                    Text(
                        "${observasi.namaLokasi} - ${tampilTanggal(observasi.tanggal)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                    Text("${observasi.jumlahIndividu} individu", style = MaterialTheme.typography.bodySmall)
                    if (tampilPengamat) {
                        Text(
                            "Oleh ${observasi.namaPengamat}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Text(
                    observasi.statusValidasi.replaceFirstChar { it.uppercase() },
                    color = WarnaStatus.untuk(observasi.statusValidasi),
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}
