package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.chan.bioobserve.ui.theme.HijauGelapBaru
import com.chan.bioobserve.ui.theme.Lime
import com.chan.bioobserve.ui.theme.LokalDesainBaru

/** Bilah judul layar. Gaya baru hanya aktif pada rute yang dibungkus TemaBaru. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BilahAtas(
    judul: String,
    onKembali: (() -> Unit)? = null,
    aksi: @Composable RowScope.() -> Unit = {},
    subjudul: String? = null
) {
    val baru = LokalDesainBaru.current
    val latar = if (baru) HijauGelapBaru else MaterialTheme.colorScheme.primary
    val isi = if (baru) Color.White else MaterialTheme.colorScheme.onPrimary

    TopAppBar(
        modifier = if (baru) Modifier.clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp)) else Modifier,
        expandedHeight = if (baru) {
            if (subjudul != null) 96.dp else 80.dp
        } else 64.dp,
        title = {
            Column {
                if (baru && subjudul != null) {
                    Text(subjudul, style = MaterialTheme.typography.labelSmall, color = Lime)
                }
                Text(
                    judul,
                    style = if (baru) MaterialTheme.typography.titleLarge else MaterialTheme.typography.titleMedium,
                    fontWeight = if (baru) FontWeight.SemiBold else FontWeight.Bold,
                    color = isi
                )
            }
        },
        navigationIcon = {
            if (onKembali != null) {
                if (baru) {
                    IconButton(onClick = onKembali) {
                        Surface(shape = CircleShape, color = Color.White, modifier = Modifier.size(34.dp)) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = HijauGelapBaru)
                            }
                        }
                    }
                } else {
                    IconButton(onClick = onKembali) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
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
