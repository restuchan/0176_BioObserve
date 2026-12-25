package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** Baris label dan nilai pada halaman detail. */
@Composable
fun BarisInfo(label: String, nilai: String?) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
        Text(label, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(0.4f))
        Text(if (nilai.isNullOrBlank()) "-" else nilai, modifier = Modifier.weight(0.6f))
    }
}

/** Kartu angka ringkasan (contoh: jumlah observasi). */
@Composable
fun KartuAngka(judul: String, nilai: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(nilai, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(judul, style = MaterialTheme.typography.bodySmall)
        }
    }
}
