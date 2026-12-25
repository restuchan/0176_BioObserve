package com.chan.bioobserve.view.komponen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.chan.bioobserve.util.BerkasLokal
import java.io.File

/**
 * Dialog pilihan sumber foto (kamera atau galeri). Foto yang dipilih disalin ke penyimpanan lokal
 * aplikasi, dikompres, lalu dikirim lewat [onFoto].
 */
@Composable
fun PemilihFotoDialog(tampil: Boolean, onTutup: () -> Unit, onFoto: (File) -> Unit) {
    val konteks = LocalContext.current
    var uriKamera by remember { mutableStateOf<Uri?>(null) }

    val galeri = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) BerkasLokal.salinDariUri(konteks, uri)?.let(onFoto)
    }
    val kamera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { berhasil ->
        val uri = uriKamera
        if (berhasil && uri != null) BerkasLokal.salinDariUri(konteks, uri)?.let(onFoto)
    }

    if (tampil) {
        AlertDialog(
            onDismissRequest = onTutup,
            title = { Text("Pilih sumber foto") },
            text = { Text("Ambil foto dengan kamera atau pilih dari galeri.") },
            confirmButton = {
                TextButton(onClick = {
                    val (_, uri) = BerkasLokal.buatBerkasKamera(konteks)
                    uriKamera = uri
                    onTutup()
                    kamera.launch(uri)
                }) { Text("Kamera") }
            },
            dismissButton = {
                TextButton(onClick = {
                    onTutup()
                    galeri.launch("image/*")
                }) { Text("Galeri") }
            }
        )
    }
}
