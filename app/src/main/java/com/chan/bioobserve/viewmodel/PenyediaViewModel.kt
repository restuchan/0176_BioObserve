package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.chan.bioobserve.repositori.AplikasiBioObserve

/** Pabrik ViewModel: menyuntikkan repositori dari ContainerApp ke setiap ViewModel. */
object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { SplashViewModel(aplikasi().container.authRepositori) }
        initializer { LoginViewModel(aplikasi().container.authRepositori) }
        initializer { RegisterViewModel(aplikasi().container.authRepositori) }
        initializer {
            val c = aplikasi().container
            BerandaViewModel(c.authRepositori, c.petaLaporanRepositori, c.observasiRepositori)
        }
        initializer {
            val c = aplikasi().container
            ProfilViewModel(c.authRepositori, c.penggunaRepositori)
        }
        initializer { KategoriViewModel(aplikasi().container.kategoriRepositori) }
        initializer {
            val c = aplikasi().container
            KatalogViewModel(c.spesiesRepositori, c.kategoriRepositori)
        }
        initializer {
            val c = aplikasi().container
            SpesiesViewModel(c.authRepositori, c.spesiesRepositori, c.kategoriRepositori)
        }
        initializer { LokasiViewModel(aplikasi().container.authRepositori, aplikasi().container.lokasiRepositori) }
        initializer { DaftarObservasiViewModel(aplikasi().container.observasiRepositori) }
        initializer {
            val c = aplikasi().container
            FormObservasiViewModel(c.observasiRepositori, c.spesiesRepositori, c.lokasiRepositori)
        }
        initializer {
            val c = aplikasi().container
            DetailObservasiViewModel(c.authRepositori, c.observasiRepositori)
        }
        initializer { GaleriViewModel(aplikasi().container.observasiRepositori) }
        initializer {
            val c = aplikasi().container
            PetaViewModel(c.petaLaporanRepositori, c.kategoriRepositori)
        }
        initializer { LaporanViewModel(aplikasi().container.petaLaporanRepositori) }
        initializer { PenggunaViewModel(aplikasi().container.authRepositori, aplikasi().container.penggunaRepositori) }
    }
}

fun CreationExtras.aplikasi(): AplikasiBioObserve =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiBioObserve)
