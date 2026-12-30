package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.chan.bioobserve.ui.theme.LokalDesainBaru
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
    aksi: @Composable RowScope.() -> Unit = {},
    subjudul: String? = null
) {
    val baru = LokalDesainBaru.current
    val latar = if (baru) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.primary
    val isi = if (baru) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onPrimary
    TopAppBar(
        title = {
            Column {
                if (baru && subjudul != null) Text(subjudul, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(judul, fontWeight = FontWeight.Bold)
            }
        },
        navigationIcon = {
            if (onKembali != null) {
                IconButton(
                    onClick = onKembali,
                    modifier = if (baru) Modifier.padding(horizontal = 4.dp).background(MaterialTheme.colorScheme.surface, CircleShape) else Modifier
                ) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
            }
        },
        actions = aksi,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = latar,
            titleContentColor = isi,
            navigationIconContentColor = isi,
            actionIconContentColor = isi
        )
    )
}
