# BioObserve (Mobile)
 
Aplikasi Android untuk mencatat, mendokumentasikan, dan memantau keanekaragaman hayati (tumbuhan, serangga, burung, dan spesies lainnya).
 
- **Nama:** Restu Chandra Fitrianto
- **NIM:** 20240140176 (Kelas D)
- **Mata kuliah:** Pengembangan Aplikasi Mobile 2026
- **Repository API:** 0176_API_BioObserve
 
## 1. Teknologi
Kotlin, Jetpack Compose (Material 3), Navigation Compose, MVVM (ViewModel + StateFlow), Retrofit (menyusul).
Backend: Node.js + Express + MySQL (repository terpisah).
 
## 2. Status Fitur
| No | Fitur | Status |
|----|-------|--------|
| 1 | Setup proyek dan struktur paket MVVM | Selesai |
| 2 | Navigasi (Navigation Compose) | Selesai (kerangka) |
| 3 | Login dan Register (UI + validasi) | Selesai (belum terhubung API) |
| 4 | Autentikasi JWT dan Refresh Token | Belum dikerjakan |
| 5 | Katalog Spesies (CRUDS) | Belum dikerjakan |
| 6 | Kategori/Klasifikasi (CRUDS) | Belum dikerjakan |
| 7 | Lokasi Penemuan (CRUDS) | Belum dikerjakan |
| 8 | Observasi Lapangan (CRUDS) | Belum dikerjakan |
| 9 | Foto Observasi (CRUDS) | Belum dikerjakan |
| 10 | Validasi Observasi (Admin) | Belum dikerjakan |
| 11 | Peta Sebaran Spesies | Belum dikerjakan |
| 12 | Laporan Keanekaragaman Hayati | Belum dikerjakan |
 
## 3. Struktur Proyek
```
app/src/main/java/com/chan/bioobserve/
  navigation/   Routes, AppNavHost
  ui/components/  komponen reusable (FormField)
  ui/screens/   Splash, Login, Register, Home
  viewmodel/    LoginViewModel, RegisterViewModel
  util/         Validators
```
 
## 4. Progress Mingguan (Weekly Progress)
 
### Minggu 1 (6 Desember 2026 - 12 Desember 2026)
- **Inisialisasi Proyek** (`7f3784a`, `c69acf2`): Initial commit repository dan penambahan dependency Navigation Compose serta ViewModel Compose.
- **Komponen dan Validasi Form** (`0764fb6`, `063256c`): Pembuatan `Validators` (email, password minimal 8 karakter, konfirmasi password) dan komponen `FormField` reusable dengan tampilan pesan error.
- **Layar Login** (`52545b0`, `7547bc7`): `LoginViewModel` dengan UI state (StateFlow) dan `LoginScreen` berbasis Jetpack Compose.
- **Layar Registrasi** (`c6ff760`, `0452d3e`): `RegisterViewModel` dengan UI state dan `RegisterScreen` lengkap dengan validasi per kolom.
- **Layar Pendukung** (`0168c24`, `f70013e`): `SplashScreen` dan `HomeScreen` sebagai placeholder.
- **Kerangka Navigasi** (`a16793c`, `fb227b0`): Daftar rute `Routes` dan `AppNavHost` (Navigation Compose) yang menghubungkan Splash, Login, Registrasi, dan Beranda pada `MainActivity`.
 
