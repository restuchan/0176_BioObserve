package com.chan.bioobserve.util

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import androidx.core.content.ContextCompat

/** Mengambil koordinat terakhir perangkat (GPS/jaringan) tanpa library tambahan. */
object LokasiPerangkat {
    fun punyaIzin(context: Context): Boolean =
        ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED

    @SuppressLint("MissingPermission")
    fun ambil(context: Context): Pair<Double, Double>? {
        if (!punyaIzin(context)) return null
        val manajer = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        val penyedia = listOf(LocationManager.GPS_PROVIDER, LocationManager.NETWORK_PROVIDER, LocationManager.PASSIVE_PROVIDER)
        for (p in penyedia) {
            try {
                val lokasi = manajer.getLastKnownLocation(p)
                if (lokasi != null) return lokasi.latitude to lokasi.longitude
            } catch (e: Exception) {
                // lanjut ke penyedia berikutnya
            }
        }
        return null
    }
}
