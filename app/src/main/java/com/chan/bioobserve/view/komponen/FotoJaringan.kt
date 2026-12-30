package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.chan.bioobserve.util.Konfigurasi
import java.io.File

/** Menampilkan foto dari server berdasarkan path dari API (Coil menyimpan cache otomatis). */
@Composable
fun FotoUrl(path: String?, modifier: Modifier = Modifier, contentScale: ContentScale = ContentScale.Crop) {
    val url = Konfigurasi.urlBerkas(path)
    if (url == null) {
        Box(
            modifier = modifier.clip(MaterialTheme.shapes.medium).background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Place, contentDescription = "Tidak ada foto", tint = MaterialTheme.colorScheme.primary)
        }
    } else {
        AsyncImage(
            model = url,
            contentDescription = "Foto",
            contentScale = contentScale,
            modifier = modifier.clip(MaterialTheme.shapes.medium)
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
        modifier = modifier.clip(MaterialTheme.shapes.medium)
    )
}
