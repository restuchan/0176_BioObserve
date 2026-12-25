package com.chan.bioobserve.view.komponen

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

/** Menampilkan pesan (bila ada) pada Snackbar lalu memanggil [onSelesai] agar pesan dibersihkan. */
@Composable
fun EfekPesan(pesan: String?, host: SnackbarHostState, onSelesai: () -> Unit) {
    LaunchedEffect(pesan) {
        if (pesan != null) {
            host.showSnackbar(pesan)
            onSelesai()
        }
    }
}
