package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.chan.bioobserve.ui.theme.HijauGelapBaru
import com.chan.bioobserve.ui.theme.Lime
import com.chan.bioobserve.ui.theme.LokalDesainBaru

/** Baris kartu putih dengan kotak ikon/inisial di kiri. */
@Composable
fun KartuBaris(
    inisial: String,
    isi: @Composable ColumnScope.() -> Unit,
    akhir: @Composable RowScope.() -> Unit = {},
    ikon: ImageVector? = null
) {
    val baru = LokalDesainBaru.current
    Surface(
        shape = RoundedCornerShape(if (baru) 24.dp else 16.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = if (baru) 2.dp else 0.dp
    ) {
        Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(if (baru) 46.dp else 44.dp)
                    .background(
                        if (baru) HijauGelapBaru else MaterialTheme.colorScheme.primaryContainer,
                        if (baru) androidx.compose.foundation.shape.CircleShape else RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (ikon != null) {
                    Icon(
                        imageVector = ikon,
                        contentDescription = null,
                        tint = if (baru) Lime else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                } else {
                    Text(
                        inisial,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (baru) Lime else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            Spacer(Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f), content = isi)
            akhir()
        }
    }
}

/** Deretan chip filter yang dapat digeser. */
@Composable
fun ChipFilter(pilihan: List<Pair<String, String>>, terpilih: String, onPilih: (String) -> Unit, modifier: Modifier = Modifier) {
    val baru = LokalDesainBaru.current
    Row(modifier = modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        pilihan.forEach { (nilai, label) ->
            val aktif = nilai == terpilih
            FilterChip(
                selected = aktif,
                onClick = { onPilih(nilai) },
                label = { Text(label) },
                shape = RoundedCornerShape(50),
                border = null,
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = if (baru) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant,
                    labelColor = MaterialTheme.colorScheme.onSurface,
                    selectedContainerColor = if (baru) HijauGelapBaru else MaterialTheme.colorScheme.primary,
                    selectedLabelColor = if (baru) Lime else MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    }
}

/** Tombol lebar di bagian bawah layar. */
@Composable
fun TombolBawah(teks: String, onClick: () -> Unit, marginHorizontal: Dp = 16.dp) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(horizontal = marginHorizontal, vertical = 8.dp).heightIn(min = 48.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = HijauGelapBaru, contentColor = Color.White)
    ) { Text(teks) }
}
