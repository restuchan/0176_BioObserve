package com.chan.bioobserve.view.komponen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

/**
 * Menjalankan [aksi] setiap layar kembali aktif (termasuk saat pertama tampil),
 * sehingga data selalu segar setelah pengguna kembali dari layar form atau detail.
 */
@Composable
fun SaatLanjut(aksi: () -> Unit) {
    val pemilik = LocalLifecycleOwner.current
    val aksiTerkini by rememberUpdatedState(aksi)
    DisposableEffect(pemilik) {
        val pengamat = LifecycleEventObserver { _, peristiwa ->
            if (peristiwa == Lifecycle.Event.ON_RESUME) aksiTerkini()
        }
        pemilik.lifecycle.addObserver(pengamat)
        onDispose { pemilik.lifecycle.removeObserver(pengamat) }
    }
}
