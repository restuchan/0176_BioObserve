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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import com.chan.bioobserve.R
import com.chan.bioobserve.ui.theme.LokalDesainBaru
import com.chan.bioobserve.util.Konfigurasi
import java.io.File

/** Menampilkan foto dari URL API. Placeholder redesign memakai bidang hijau dan ikon foto. */
@Composable
fun FotoUrl(path: String?, modifier: Modifier = Modifier, contentScale: ContentScale = ContentScale.Crop) {
    val url = Konfigurasi.urlBerkas(path)
    val baru = LokalDesainBaru.current
    if (url == null) {
        Box(
            modifier = modifier
                .clip(MaterialTheme.shapes.medium)
                .background(if (baru) Color(0xFF80A08A) else MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            if (baru) {
                Icon(
                    painter = painterResource(R.drawable.ic_bioobserve_image),
                    contentDescription = "Foto belum tersedia",
                    tint = Color.White
                )
            } else {
                Icon(Icons.Default.Place, contentDescription = "Tidak ada foto", tint = MaterialTheme.colorScheme.primary)
            }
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

/** Menampilkan foto dari berkas lokal yang dipilih pengguna. */
@Composable
fun FotoBerkas(berkas: File, modifier: Modifier = Modifier, contentScale: ContentScale = ContentScale.Crop) {
    AsyncImage(
        model = berkas,
        contentDescription = "Foto lokal",
        contentScale = contentScale,
        modifier = modifier.clip(MaterialTheme.shapes.medium)
    )
}
