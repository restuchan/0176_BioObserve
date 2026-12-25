package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.chan.bioobserve.util.Konfigurasi
import java.io.File

/** Menampilkan foto dari server berdasarkan path dari API (Coil menyimpan cache otomatis). */
@Composable
fun FotoUrl(path: String?, modifier: Modifier = Modifier, contentScale: ContentScale = ContentScale.Crop) {
    val url = Konfigurasi.urlBerkas(path)
    if (url == null) {
        Box(
            modifier = modifier.clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) { Text("Tidak ada foto", style = MaterialTheme.typography.bodySmall) }
    } else {
        AsyncImage(
            model = url,
            contentDescription = "Foto",
            contentScale = contentScale,
            modifier = modifier.clip(RoundedCornerShape(8.dp))
        )
    }
}

/** Menampilkan foto dari berkas lokal (salinan di penyimpanan aplikasi). */
@Composable
fun FotoBerkas(berkas: File, modifier: Modifier = Modifier, contentScale: ContentScale = ContentScale.Crop) {
    AsyncImage(
        model = berkas,
        contentDescription = "Foto lokal",
        contentScale = contentScale,
        modifier = modifier.clip(RoundedCornerShape(8.dp))
    )
}
