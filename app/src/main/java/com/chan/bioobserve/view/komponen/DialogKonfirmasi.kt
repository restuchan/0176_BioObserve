package com.chan.bioobserve.view.komponen

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun DialogKonfirmasi(
    judul: String,
    pesan: String,
    onYa: () -> Unit,
    onBatal: () -> Unit,
    teksYa: String = "Ya"
) {
    AlertDialog(
        onDismissRequest = onBatal,
        title = { Text(judul) },
        text = { Text(pesan) },
        confirmButton = { TextButton(onClick = onYa) { Text(teksYa) } },
        dismissButton = { TextButton(onClick = onBatal) { Text("Batal") } }
    )
}
