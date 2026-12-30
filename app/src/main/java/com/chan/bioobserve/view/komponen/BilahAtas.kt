package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight

/** Bilah judul layar berwarna hijau utama. Tombol kembali tampil bila [onKembali] diberikan. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BilahAtas(
    judul: String,
    onKembali: (() -> Unit)? = null,
    aksi: @Composable RowScope.() -> Unit = {}
) {
    TopAppBar(
        title = { Text(judul, fontWeight = FontWeight.Bold) },
        navigationIcon = {
            if (onKembali != null) {
                IconButton(onClick = onKembali) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
            }
        },
        actions = aksi,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}
