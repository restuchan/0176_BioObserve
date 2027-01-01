# BioObserve (Mobile)

Aplikasi Android untuk mencatat, mendokumentasikan, dan memantau keanekaragaman hayati (tumbuhan, serangga, burung, dan spesies lainnya).

- **Nama:** Restu Chandra Fitrianto
- **NIM:** 20240140176 (Kelas D)
- **Mata kuliah:** Pengembangan Aplikasi Mobile 2026
- **Repository API:** [0176_API_BioObserve](https://github.com/restuchan/0176_API_BioObserve)

## 1. Teknologi
- Kotlin dan Jetpack Compose (Material 3)
- Navigation Compose
- MVVM (ViewModel + StateFlow)
- Retrofit, OkHttp, dan Gson (REST API, JSON)
- DataStore (token sesi)
- Coil (gambar) dan osmdroid (peta OpenStreetMap)
- MySQL di sisi server (lihat repository API)

## 2. Status Fitur
| No | Fitur | Status |
|----|-------|--------|
| 1 | Struktur MVVM dan navigasi | Selesai |
| 2 | Login, register, JWT, refresh token otomatis, logout | Selesai |
| 3 | Otorisasi berbasis peran (Admin dan Observer) | Selesai |
| 4 | Katalog spesies (CRUDS + foto referensi) | Selesai |
| 5 | Kategori/klasifikasi (CRUDS) | Selesai |
| 6 | Lokasi penemuan (CRUDS, peta, GPS) | Selesai |
| 7 | Observasi lapangan (CRUDS) | Selesai |
| 8 | Foto observasi (kamera/galeri, salinan lokal, CRUDS) | Selesai |
| 9 | Validasi observasi oleh Admin | Selesai |
| 10 | Peta sebaran spesies | Selesai |
| 11 | Laporan keanekaragaman hayati dan grafik | Selesai |
| 12 | Kelola pengguna dan profil | Selesai |
| 13 | Temuan terbaru di beranda Observer | Selesai |

## 3. Cara Menjalankan
1. Jalankan backend dari repository API (MySQL aktif, SQL sudah diimport, lalu `npm start`).
2. Buka proyek ini di Android Studio dan tunggu Gradle sync selesai.
3. Emulator memakai `http://10.0.2.2:3000/`. Untuk HP fisik, ganti `BASE_URL` di `util/Konfigurasi.kt` dengan IP laptop.
4. Klik **Run**.

## 4. Struktur Proyek
```
app/src/main/java/com/chan/bioobserve/
  modeldata/     data class API
  repositori/    ApiService, penyimpanan token, repositori tiap fitur
  viewmodel/     ViewModel tiap layar dan PenyediaViewModel
  ui/theme/      warna, tipografi, bentuk, tema
  util/          validator, konfigurasi, berkas lokal, lokasi, format
  view/          layar (Halaman*)
    controlNavigasi/  PetaNavigasi
    route/            Destinasi
    komponen/         komponen UI reusable
```

## 5. Desain Antarmuka
- Tema Material 3 bernuansa hijau (hijau tua, lime, krem), dengan mode terang dan gelap.
- Navigasi bawah yang menyesuaikan peran pengguna.
- Komponen reusable untuk kartu, bilah atas, pencarian, filter, form, dan status.
- Warna status validasi dan status konservasi.

## 6. Progress Mingguan (Weekly Progress)
Disusun berdasarkan riwayat git commit.

### Minggu 1 (6 Desember 2026)
- **Inisialisasi** (`7f3784a`, `c69acf2`, `3507536`): initial commit, dependency Navigation Compose dan ViewModel, README awal.
- **Form autentikasi** (`0764fb6`, `063256c`): `Validators` dan komponen `FormField`.
- **Login dan register** (`52545b0`, `7547bc7`, `c6ff760`, `0452d3e`): ViewModel dan layar.
- **Navigasi awal** (`0168c24`, `f70013e`, `a16793c`, `fb227b0`): splash, home sementara, rute, dan `AppNavHost`.

### Minggu 2 (20 Desember 2026)
- **Refactor struktur** (`fd1b1ed`, `32f2ea7`, `b543659`, `8724a6a`): package `view`, penamaan `Halaman*`, `Destinasi`, dan `PetaNavigasi`.

### Minggu 3 (26 Desember 2026)
- **Konfigurasi** (`6d9e8ea`, `fc982c1`, `7a2e36d`): dependency Retrofit, DataStore, Coil, osmdroid, izin, dan FileProvider.
- **Model data** (`7fcef53`, `798d2e8`, `0dd2e43`, `26613ea`, `60cc9f0`, `6a60c27`, `e195a3f`, `236e30d`).
- **Utilitas** (`17cb41e`, `81070cc`, `44bc85a`): konfigurasi server, berkas lokal, multipart, GPS, dan validator.
- **API dan repositori** (`9814676`, `fddfa13`, `90b9bd0`, `0074a4e`, `f2901dc`, `765470a`, `93fb8d2`, `35ba9a2`, `05d5bd9`): ApiService, token sesi, refresh token, dan repositori.
- **ViewModel** (`87c8498`, `3610b08`, `41192a5`, `4b7be0b`, `df9d456`, `5a3894a`).
- **Komponen UI** (`d08ae3a`, `42a2c8d`, `dcfb619`).
- **Layar dan navigasi** (`687e8f5`, `d460d91`, `07bd782`, `2894e01`, `7c93a09`, `de27d98`, `e0d13c0`, `0b28bed`, `cf4eeff`, `fe166f7`): seluruh halaman fitur dan navigasi berbasis peran.
- **Dokumentasi** (`30b3af7`).

### Minggu 4 (30 - 31 Desember 2026)
- **Tema dan komponen** (`4f423fc`, `8506bcf`, `bb84e54`, `692b581`, `85853f8`, `b709bd4`).
- **Penyempurnaan halaman** (`ac3aa55`, `243fc74`, `29be0f4`, `7c22971`, `d07182c`, `61291e1`, `b8700f8`, `26ff918`, `4e37b03`).
- **Validasi input** (`da30ef5`): nama registrasi tanpa angka dan dibatasi panjangnya.
- **Redesign UI** (`d46f71b`, `085b78c`, `6843b5d`, `14f7aa7`, `3e9795c`, `e5aba63`, `cc8ab75`, `167a05f`, `1581feb`, `fb9add9`, `89cfee4`, `8f4fa29`).
- **Temuan terbaru** (`693c9d6`): daftar observasi terbaru di beranda.
- **Design system** (`f6361f4`, `2de3fec`, `5282bf0`, `cf461de`, `dad975a`): ikon, komponen bersama, navigasi bawah, dashboard, dan halaman pengelolaan.