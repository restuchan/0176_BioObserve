package com.chan.bioobserve.util

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

fun String.keBody(): RequestBody = this.toRequestBody("text/plain".toMediaType())

/** Membungkus berkas gambar (JPEG) menjadi bagian multipart dengan nama field tertentu. */
fun File.keBagianMultipart(namaField: String): MultipartBody.Part =
    MultipartBody.Part.createFormData(namaField, this.name, this.asRequestBody("image/jpeg".toMediaType()))
