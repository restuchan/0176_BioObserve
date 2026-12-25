# BioObserve (Mobile)

Aplikasi Android untuk mencatat, mendokumentasikan, dan memantau keanekaragaman hayati (tumbuhan, serangga, burung, dan spesies lainnya).

- **Nama:** Restu Chandra Fitrianto
- **NIM:** 20240140176 (Kelas D)
- **Mata kuliah:** Pengembangan Aplikasi Mobile 2026
- **Repository API:** 0176_API_BioObserve

## 1. Teknologi
Kotlin, Jetpack Compose (Material 3), Navigation Compose, MVVM (ViewModel + StateFlow), Retrofit + OkHttp + Gson,
DataStore (token sesi), Coil (gambar), osmdroid (peta OpenStreetMap). Basis data MySQL berada di server (repo API).

## 2. Status Fitur
| No | Fitur | Status |
|----|-------|--------|
| 1 | Setup proyek, struktur package MVVM, navigasi | Selesai |
| 2 | Autentikasi: login, register, JWT, refresh token otomatis, logout | Selesai |
| 3 | Otorisasi berbasis peran (menu Admin dan Observer berbeda) | Selesai |
| 4 | Katalog spesies (CRUDS + foto referensi) | Selesai |
| 5 | Kategori/klasifikasi (CRUDS) | Selesai |
| 6 | Lokasi penemuan (CRUDS, peta dan GPS) | Selesai |
| 7 | Observasi lapangan (CRUDS) | Selesai |
| 8 | Foto observasi (kamera/galeri, salinan lokal, CRUDS) | Selesai |
| 9 | Validasi observasi oleh Admin | Selesai |
| 10 | Peta sebaran spesies | Selesai |
| 11 | Laporan keanekaragaman hayati (+ grafik batang sederhana) | Selesai |
| 12 | Kelola pengguna dan profil | Selesai |

## 3. Struktur Proyek
```
app/src/main/java/com/chan/bioobserve/
  modeldata/     data class API (Pengguna, Spesies, Observasi, Laporan, dst.)
  repositori/    ApiService (Retrofit), PenyimpanTokenSesi (DataStore), PembaruToken, repositori per fitur
  viewmodel/     ViewModel tiap layar dan PenyediaViewModel
  util/          Validators, Konfigurasi, BerkasLokal, LokasiPerangkat, Format
  view/          Halaman* (layar)
    controlNavigasi/  PetaNavigasi
    route/            Destinasi
    komponen/         komponen reusable (FormField, KotakCari, PetaOsm, PemilihFotoDialog, dst.)
```

## 4. Progress Mingguan (Weekly Progress)

### Minggu 1
- **Inisialisasi Proyek** (`7f3784a`, `c69acf2`): Initial commit repository dan penambahan dependency Navigation Compose serta ViewModel Compose.
- **Komponen dan Validasi Form** (`0764fb6`, `063256c`): Pembuatan `Validators` (email, password minimal 8 karakter, konfirmasi password) dan komponen `FormField` reusable dengan tampilan pesan error.
- **Layar Login** (`52545b0`, `7547bc7`): `LoginViewModel` dengan UI state (StateFlow) dan `LoginScreen` berbasis Jetpack Compose.
- **Layar Registrasi** (`c6ff760`, `0452d3e`): `RegisterViewModel` dengan UI state dan `RegisterScreen` lengkap dengan validasi per kolom.
- **Layar Pendukung** (`0168c24`, `f70013e`): `SplashScreen` dan `HomeScreen` sebagai placeholder.
- **Kerangka Navigasi** (`a16793c`, `fb227b0`): Daftar rute dan `AppNavHost` (Navigation Compose) yang menghubungkan Splash, Login, Registrasi, dan Beranda.

### Minggu 2
- **Penyusunan Ulang Struktur Package** (`hash`, `hash`, `hash`, `hash`): Struktur `view`, `view.route`, `view.controlNavigasi`, dan `view.komponen`; penamaan `Halaman*`, `Destinasi`, dan `PetaNavigasi`.
- **Konfigurasi dan Model Data** (`hash`, `hash`, `hash`, `hash`, `hash`, `hash`): Dependency Retrofit, DataStore, Coil, osmdroid; manifest dan FileProvider; model data API.
- **Utilitas** (`hash`, `hash`, `hash`, `hash`): Konfigurasi alamat server, format, pembungkus multipart, penyimpanan berkas lokal (salin dan kompres foto), dan pengambil lokasi GPS.
- **Lapisan Repositori** (`hash`, `hash`, `hash`, `hash`, `hash`, `hash`, `hash`, `hash`): Hasil panggilan API, `ApiService` Retrofit, penyimpan sesi DataStore, refresh token otomatis, serta repositori tiap fitur.
- **ViewModel** (`hash`, `hash`, `hash`, `hash`, `hash`, `hash`): ViewModel dengan pabrik `PenyediaViewModel` untuk seluruh layar.
- **Komponen UI** (`hash`, `hash`): Komponen reusable termasuk pemilih foto kamera/galeri dan peta OpenStreetMap.
- **Layar dan Navigasi** (`hash`, `hash`, `hash`, `hash`, `hash`, `hash`, `hash`, `hash`): Login dan register terhubung API, katalog dan form spesies, kategori, lokasi, observasi dan foto, galeri, peta, laporan, pengguna, profil, serta navigasi berbasis peran.
