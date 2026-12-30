package com.chan.bioobserve.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.view.komponen.DialogKonfirmasi
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.FotoBerkas
import com.chan.bioobserve.view.komponen.FotoUrl
import com.chan.bioobserve.view.komponen.Memuat
import com.chan.bioobserve.view.komponen.PemilihFotoDialog
import com.chan.bioobserve.view.komponen.SaatLanjut
import com.chan.bioobserve.viewmodel.PenyediaViewModel
import com.chan.bioobserve.viewmodel.ProfilViewModel

private val HijauProfil = Color(0xFF123D2B)
private val KrimProfil = Color(0xFFF5F5ED)

/** Profil pengguna: ubah nama dan foto profil, serta logout. */
@Composable
fun HalamanProfil(
    onLogout: () -> Unit,
    viewModel: ProfilViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    var dialogFoto by remember { mutableStateOf(false) }
    var konfirmasiLogout by remember { mutableStateOf(false) }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }
    PemilihFotoDialog(tampil = dialogFoto, onTutup = { dialogFoto = false }, onFoto = viewModel::pilihFoto)

    Scaffold(containerColor = KrimProfil, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Profil Saya", style = MaterialTheme.typography.headlineSmall, color = HijauProfil, fontWeight = FontWeight.Bold)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box {
                        val avatar = Modifier.size(88.dp).clip(CircleShape).border(2.dp, Color(0xFFE4EAE2), CircleShape)
                        val baru = state.fotoBaru
                        if (baru != null) FotoBerkas(baru, avatar) else FotoUrl(state.profil?.fotoProfil, avatar)
                        IconButton(
                            onClick = { dialogFoto = true },
                            modifier = Modifier.align(Alignment.BottomEnd).size(30.dp).clip(CircleShape).background(HijauProfil)
                        ) {
                            Icon(Icons.Default.Edit, contentDescription = "Ubah foto profil", tint = Color.White, modifier = Modifier.size(16.dp))
                        }
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(state.profil?.nama ?: "", style = MaterialTheme.typography.titleLarge, color = HijauProfil, fontWeight = FontWeight.Bold)
                        Text(state.profil?.email ?: "", style = MaterialTheme.typography.bodySmall, color = Color(0xFF68736B))
                        Surface(shape = RoundedCornerShape(50), color = Color(0xFFE2F0D9)) {
                            Text(
                                if (state.profil?.role == "admin") "Admin" else "Observer",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                color = HijauProfil,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Informasi profil", style = MaterialTheme.typography.titleMedium, color = HijauProfil, fontWeight = FontWeight.Bold)
                    if (state.memuat && state.profil == null) Memuat()
                    OutlinedTextField(
                        value = state.nama,
                        onValueChange = viewModel::onNamaChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Nama") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                        isError = state.namaError != null,
                        supportingText = { state.namaError?.let { Text(it) } },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp)
                    )
                    OutlinedButton(
                        onClick = { dialogFoto = true },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Ubah foto profil")
                    }
                    Button(
                        onClick = { viewModel.simpan() },
                        enabled = !state.menyimpan,
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(17.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = HijauProfil)
                    ) {
                        if (state.menyimpan) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp, color = Color.White)
                        else Text("Simpan perubahan", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            OutlinedButton(
                onClick = { konfirmasiLogout = true },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFB33A32))
            ) { Text("Keluar dari akun") }
        }
    }

    if (konfirmasiLogout) {
        DialogKonfirmasi(
            judul = "Logout",
            pesan = "Anda akan keluar dari akun ini.",
            onYa = {
                konfirmasiLogout = false
                viewModel.logout(onLogout)
            },
            onBatal = { konfirmasiLogout = false },
            teksYa = "Logout"
        )
    }
}
