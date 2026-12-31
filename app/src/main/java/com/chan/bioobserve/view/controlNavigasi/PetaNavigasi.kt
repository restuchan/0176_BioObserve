package com.chan.bioobserve.view.controlNavigasi

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.NamedNavArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.chan.bioobserve.R
import com.chan.bioobserve.repositori.AplikasiBioObserve
import com.chan.bioobserve.ui.theme.HijauGelapBaru
import com.chan.bioobserve.ui.theme.Lime
import com.chan.bioobserve.ui.theme.TemaBaru
import com.chan.bioobserve.view.*
import com.chan.bioobserve.view.route.Destinasi

private data class MenuBawah(
    val rute: String,
    val label: String,
    val ikon: ImageVector? = null,
    val ikonRes: Int? = null
)

private val menuObserver = listOf(
    MenuBawah(Destinasi.BERANDA, "Beranda", ikon = Icons.Default.Home),
    MenuBawah(Destinasi.KATALOG, "Katalog", ikonRes = R.drawable.ic_bioobserve_book),
    MenuBawah(Destinasi.DAFTAR_OBSERVASI, "Observasi", ikonRes = R.drawable.ic_bioobserve_binoculars),
    MenuBawah(Destinasi.PETA, "Peta", ikonRes = R.drawable.ic_bioobserve_map_fold),
    MenuBawah(Destinasi.PROFIL, "Profil", ikon = Icons.Default.Person)
)

private val menuAdmin = listOf(
    MenuBawah(Destinasi.DASHBOARD, "Dashboard", ikon = Icons.Default.Home),
    MenuBawah(Destinasi.KATALOG, "Katalog", ikonRes = R.drawable.ic_bioobserve_book),
    MenuBawah(Destinasi.ANTRIAN_VALIDASI, "Validasi", ikonRes = R.drawable.ic_bioobserve_shield),
    MenuBawah(Destinasi.LAPORAN, "Laporan", ikonRes = R.drawable.ic_bioobserve_chart),
    MenuBawah(Destinasi.PROFIL, "Profil", ikon = Icons.Default.Person)
)

private fun berandaUntuk(peran: String?) = if (peran == "admin") Destinasi.DASHBOARD else Destinasi.BERANDA

private val argumenId = listOf(navArgument(Destinasi.ARG_ID) { type = NavType.IntType })

/** Sama seperti composable(), tetapi dibungkus tema desain baru. */
private fun NavGraphBuilder.halamanBaru(
    rute: String,
    arguments: List<NamedNavArgument> = emptyList(),
    isi: @Composable (NavBackStackEntry) -> Unit
) {
    composable(rute, arguments = arguments) { entri -> TemaBaru { isi(entri) } }
}

/** Peta navigasi aplikasi: seluruh rute, bilah navigasi bawah berbasis peran, dan penanganan sesi berakhir. */
@Composable
fun PetaNavigasi(navController: NavHostController = rememberNavController()) {
    val konteks = LocalContext.current
    val penyimpan = (konteks.applicationContext as AplikasiBioObserve).container.penyimpan
    val peran by penyimpan.peran.collectAsState()
    val entri by navController.currentBackStackEntryAsState()
    val rute = entri?.destination?.route
    val adalahAdmin = peran == "admin"
    val menu = if (adalahAdmin) menuAdmin else menuObserver

    // Bila refresh token gagal, pengguna dikembalikan ke layar Login
    LaunchedEffect(Unit) {
        penyimpan.sesiBerakhir.collect {
            navController.navigate(Destinasi.LOGIN) { popUpTo(navController.graph.id) { inclusive = true } }
        }
    }

    fun keTab(tujuan: String) {
        navController.navigate(tujuan) {
            popUpTo(berandaUntuk(peran)) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        bottomBar = {
            if (peran != null && menu.any { it.rute == rute }) {
                NavigationBar(
                    modifier = Modifier
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .clip(RoundedCornerShape(24.dp)),
                    containerColor = HijauGelapBaru,
                    tonalElevation = 0.dp,
                    windowInsets = WindowInsets(0, 0, 0, 0)
                ) {
                    menu.forEach { m ->
                        NavigationBarItem(
                            selected = rute == m.rute,
                            onClick = { keTab(m.rute) },
                            icon = {
                                if (m.ikonRes != null) {
                                    Icon(painterResource(m.ikonRes), contentDescription = m.label)
                                } else {
                                    Icon(m.ikon ?: Icons.Default.Home, contentDescription = m.label)
                                }
                            },
                            label = { Text(m.label) },
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = Lime,
                                selectedIconColor = HijauGelapBaru,
                                selectedTextColor = Lime,
                                unselectedIconColor = Color(0xFFC9D8CD),
                                unselectedTextColor = Color(0xFFC9D8CD)
                            )
                        )
                    }
                }
            }
        },
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { padding ->
        NavHost(navController = navController, startDestination = Destinasi.SPLASH, modifier = Modifier.padding(padding)) {

            composable(Destinasi.SPLASH) {
                HalamanSplash(
                    onSudahLogin = { p -> navController.navigate(berandaUntuk(p)) { popUpTo(Destinasi.SPLASH) { inclusive = true } } },
                    onBelumLogin = { navController.navigate(Destinasi.LOGIN) { popUpTo(Destinasi.SPLASH) { inclusive = true } } }
                )
            }
            composable(Destinasi.LOGIN) {
                HalamanLogin(
                    onLoginSukses = { p -> navController.navigate(berandaUntuk(p)) { popUpTo(Destinasi.LOGIN) { inclusive = true } } },
                    onKeRegister = { navController.navigate(Destinasi.REGISTER) }
                )
            }
            composable(Destinasi.REGISTER) {
                HalamanRegister(
                    onBerhasil = { navController.popBackStack() },
                    onKembali = { navController.popBackStack() }
                )
            }

            halamanBaru(Destinasi.BERANDA) {
                HalamanBeranda(
                    onTambahObservasi = { navController.navigate(Destinasi.formObservasi()) },
                    onDaftarLokasi = { navController.navigate(Destinasi.DAFTAR_LOKASI) },
                    onGaleri = { navController.navigate(Destinasi.GALERI) },
                    onLaporan = { navController.navigate(Destinasi.LAPORAN) },
                    onDaftarObservasi = { navController.navigate(Destinasi.DAFTAR_OBSERVASI) },
                    onBukaObservasi = { navController.navigate(Destinasi.detailObservasi(it)) }
                )
            }
            halamanBaru(Destinasi.DASHBOARD) {
                HalamanDashboardAdmin(
                    onAntrianValidasi = { keTab(Destinasi.ANTRIAN_VALIDASI) },
                    onSemuaObservasi = { navController.navigate(Destinasi.DAFTAR_OBSERVASI) },
                    onKategori = { navController.navigate(Destinasi.KATEGORI) },
                    onLokasi = { navController.navigate(Destinasi.DAFTAR_LOKASI) },
                    onPengguna = { navController.navigate(Destinasi.PENGGUNA) },
                    onGaleri = { navController.navigate(Destinasi.GALERI) },
                    onPeta = { navController.navigate(Destinasi.PETA) }
                )
            }

            // ---------- Spesies dan kategori
            halamanBaru(Destinasi.KATALOG) {
                HalamanKatalog(
                    adalahAdmin = adalahAdmin,
                    onDetail = { navController.navigate(Destinasi.detailSpesies(it)) },
                    onTambah = { navController.navigate(Destinasi.formSpesies()) }
                )
            }
            halamanBaru(Destinasi.DETAIL_SPESIES, arguments = argumenId) { e ->
                val id = e.arguments?.getInt(Destinasi.ARG_ID) ?: 0
                HalamanDetailSpesies(
                    id = id,
                    onKembali = { navController.popBackStack() },
                    onUbah = { navController.navigate(Destinasi.formSpesies(id)) },
                    onSelesaiHapus = { navController.popBackStack() }
                )
            }
            halamanBaru(Destinasi.FORM_SPESIES, arguments = argumenId) { e ->
                val id = e.arguments?.getInt(Destinasi.ARG_ID) ?: 0
                HalamanFormSpesies(
                    id = id,
                    onKembali = { navController.popBackStack() },
                    onSelesai = { navController.popBackStack() }
                )
            }
            halamanBaru(Destinasi.KATEGORI) { HalamanKategori(onKembali = { navController.popBackStack() }) }

            // ---------- Observasi dan foto
            halamanBaru(Destinasi.DAFTAR_OBSERVASI) {
                HalamanDaftarObservasi(
                    antrian = false,
                    adalahAdmin = adalahAdmin,
                    onDetail = { navController.navigate(Destinasi.detailObservasi(it)) },
                    onTambah = { navController.navigate(Destinasi.formObservasi()) },
                    onKembali = if (adalahAdmin) ({ navController.popBackStack() }) else null
                )
            }
            halamanBaru(Destinasi.ANTRIAN_VALIDASI) {
                HalamanDaftarObservasi(
                    antrian = true,
                    adalahAdmin = adalahAdmin,
                    onDetail = { navController.navigate(Destinasi.detailObservasi(it)) },
                    onTambah = {},
                    onKembali = null
                )
            }
            halamanBaru(Destinasi.DETAIL_OBSERVASI, arguments = argumenId) { e ->
                val id = e.arguments?.getInt(Destinasi.ARG_ID) ?: 0
                HalamanDetailObservasi(
                    id = id,
                    onKembali = { navController.popBackStack() },
                    onUbah = { navController.navigate(Destinasi.formObservasi(id)) },
                    onSelesaiHapus = { navController.popBackStack() }
                )
            }
            halamanBaru(Destinasi.FORM_OBSERVASI, arguments = argumenId) { e ->
                val id = e.arguments?.getInt(Destinasi.ARG_ID) ?: 0
                HalamanFormObservasi(
                    id = id,
                    onKembali = { navController.popBackStack() },
                    onTambahLokasi = { navController.navigate(Destinasi.formLokasi()) },
                    onSelesai = { idObservasi ->
                        // Setelah menyimpan, buka detail agar foto dapat ditambahkan
                        navController.navigate(Destinasi.detailObservasi(idObservasi)) {
                            popUpTo(Destinasi.FORM_OBSERVASI) { inclusive = true }
                        }
                    }
                )
            }
            halamanBaru(Destinasi.GALERI) {
                HalamanGaleri(
                    onKembali = { navController.popBackStack() },
                    onBukaObservasi = { navController.navigate(Destinasi.detailObservasi(it)) }
                )
            }

            // ---------- Lokasi
            halamanBaru(Destinasi.DAFTAR_LOKASI) {
                HalamanDaftarLokasi(
                    onKembali = { navController.popBackStack() },
                    onTambah = { navController.navigate(Destinasi.formLokasi()) },
                    onUbah = { navController.navigate(Destinasi.formLokasi(it)) }
                )
            }
            halamanBaru(Destinasi.FORM_LOKASI, arguments = argumenId) { e ->
                val id = e.arguments?.getInt(Destinasi.ARG_ID) ?: 0
                HalamanFormLokasi(
                    id = id,
                    onKembali = { navController.popBackStack() },
                    onSelesai = { navController.popBackStack() }
                )
            }

            // ---------- Peta, laporan, pengguna, profil
            halamanBaru(Destinasi.PETA) {
                HalamanPeta(
                    onDetailObservasi = { navController.navigate(Destinasi.detailObservasi(it)) },
                    onKembali = if (adalahAdmin) ({ navController.popBackStack() }) else null
                )
            }
            halamanBaru(Destinasi.LAPORAN) {
                HalamanLaporan(onKembali = if (adalahAdmin) null else ({ navController.popBackStack() }))
            }
            halamanBaru(Destinasi.PENGGUNA) { HalamanPengguna(onKembali = { navController.popBackStack() }) }
            composable(Destinasi.PROFIL) {
                HalamanProfil(
                    onLogout = {
                        navController.navigate(Destinasi.LOGIN) { popUpTo(navController.graph.id) { inclusive = true } }
                    }
                )
            }
        }
    }
}
