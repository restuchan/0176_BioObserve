package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

/**
 * Pilihan dropdown sederhana.
 * [pilihan] berisi pasangan (nilai, label). [nilaiTerpilih] null berarti belum dipilih.
 */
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
    val teks = pilihan.firstOrNull { it.first == nilaiTerpilih }?.second ?: "Pilih"
    Column(modifier = modifier.fillMaxWidth()) {
        Box {
            OutlinedButton(onClick = { terbuka = true }, shape = MaterialTheme.shapes.medium, modifier = Modifier.fillMaxWidth()) {
                Text("$label: $teks", maxLines = 1)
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
