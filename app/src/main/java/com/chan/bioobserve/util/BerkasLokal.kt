package com.chan.bioobserve.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File
import kotlin.math.max

/**
 * Penyimpanan berkas lokal: salinan foto disimpan di direktori internal aplikasi
 * (filesDir/foto) sehingga dapat dibaca kembali tanpa mengunduh ulang.
 */
object BerkasLokal {
    private fun folderFoto(context: Context): File =
        File(context.filesDir, "foto").apply { mkdirs() }

    /** Membuat berkas sementara untuk hasil kamera beserta URI FileProvider-nya. */
    fun buatBerkasKamera(context: Context): Pair<File, Uri> {
        val folder = File(context.cacheDir, "kamera").apply { mkdirs() }
        val berkas = File(folder, "kamera_${System.currentTimeMillis()}.jpg")
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", berkas)
        return berkas to uri
    }

    /** Menyalin gambar dari URI (galeri/kamera) ke folder lokal lalu mengompresnya. */
    fun salinDariUri(context: Context, uri: Uri): File? {
        return try {
            val tujuan = File(folderFoto(context), "foto_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(uri)?.use { masuk ->
                tujuan.outputStream().use { keluar -> masuk.copyTo(keluar) }
            } ?: return null
            kompres(tujuan)
        } catch (e: Exception) {
            null
        }
    }

    /** Mengecilkan sisi terpanjang menjadi maksimal [sisiMaks] px, memperbaiki orientasi, simpan sebagai JPEG. */
    fun kompres(berkas: File, sisiMaks: Int = 1600): File {
        val batas = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(berkas.path, batas)
        var sample = 1
        while (max(batas.outWidth, batas.outHeight) / sample > sisiMaks * 2) sample *= 2
        val bitmap = BitmapFactory.decodeFile(berkas.path, BitmapFactory.Options().apply { inSampleSize = sample })
            ?: return berkas
        val matriks = Matrix()
        try {
            when (ExifInterface(berkas.path).getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)) {
                ExifInterface.ORIENTATION_ROTATE_90 -> matriks.postRotate(90f)
                ExifInterface.ORIENTATION_ROTATE_180 -> matriks.postRotate(180f)
                ExifInterface.ORIENTATION_ROTATE_270 -> matriks.postRotate(270f)
            }
        } catch (e: Exception) {
            // abaikan bila data EXIF tidak terbaca
        }
        val terbesar = max(bitmap.width, bitmap.height)
        if (terbesar > sisiMaks) {
            val skala = sisiMaks.toFloat() / terbesar
            matriks.postScale(skala, skala)
        }
        val hasil = Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matriks, true)
        berkas.outputStream().use { hasil.compress(Bitmap.CompressFormat.JPEG, 80, it) }
        return berkas
    }
}
