package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.chan.bioobserve.ui.theme.LatarIsianBaru
import com.chan.bioobserve.ui.theme.LokalDesainBaru

/** Pilihan dropdown sederhana. Nilai dan pilihan tetap berasal dari pemanggil. */
@Composable
fun PilihanDropdown(
    label: String,
    pilihan: List<Pair<String, String>>,
    nilaiTerpilih: String?,
    onPilih: (String) -> Unit,
    modifier: Modifier = Modifier,
    error: String? = null
) {
    var terbuka by remember { mutableStateOf(false) }
    val baru = LokalDesainBaru.current
    val teks = pilihan.firstOrNull { it.first == nilaiTerpilih }?.second ?: "Pilih"
    Column(modifier = modifier.fillMaxWidth()) {
        Box {
            OutlinedButton(
                onClick = { terbuka = true },
                shape = MaterialTheme.shapes.medium,
                border = if (baru) BorderStroke(0.dp, Color.Transparent) else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                    containerColor = if (baru) LatarIsianBaru else Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ),
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
            ) {
                Text(if (label.isBlank()) teks else "$label: $teks", maxLines = 1, modifier = Modifier.weight(1f))
                Icon(Icons.Default.ArrowDropDown, contentDescription = "Buka pilihan")
            }
            DropdownMenu(expanded = terbuka, onDismissRequest = { terbuka = false }) {
                pilihan.forEach { (nilai, tampil) ->
                    DropdownMenuItem(
                        text = { Text(tampil) },
                        onClick = {
                            terbuka = false
                            onPilih(nilai)
                        }
                    )
                }
            }
        }
        if (error != null) {
            Text(error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }
    }
}
