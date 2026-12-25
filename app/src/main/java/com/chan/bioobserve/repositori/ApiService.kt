package com.chan.bioobserve.repositori

import com.chan.bioobserve.modeldata.*
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

/** Seluruh endpoint REST API BioObserve. */
interface ApiService {
    // ---------- Autentikasi
    @POST("api/auth/register")
    suspend fun register(@Body body: RegisterRequest): Response<ApiResponse<Pengguna>>

    @POST("api/auth/login")
    suspend fun login(@Body body: LoginRequest): Response<ApiResponse<DataLogin>>

    @POST("api/auth/logout")
    suspend fun logout(@Body body: RefreshRequest): Response<ApiResponse<Any>>

    // ---------- Pengguna
    @GET("api/users/me")
    suspend fun profil(): Response<ApiResponse<Pengguna>>

    @Multipart
    @PUT("api/users/me")
    suspend fun ubahProfil(
        @Part("nama") nama: RequestBody,
        @Part foto: MultipartBody.Part?
    ): Response<ApiResponse<Pengguna>>

    @GET("api/users")
    suspend fun daftarPengguna(
        @Query("search") cari: String?,
        @Query("page") halaman: Int,
        @Query("limit") batas: Int
    ): Response<ApiResponse<List<Pengguna>>>

    @PUT("api/users/{id}/role")
    suspend fun ubahPeran(@Path("id") id: Int, @Body body: PeranRequest): Response<ApiResponse<Pengguna>>

    @DELETE("api/users/{id}")
    suspend fun hapusPengguna(@Path("id") id: Int): Response<ApiResponse<Any>>

    // ---------- Kategori
    @GET("api/categories")
    suspend fun daftarKategori(@Query("search") cari: String?): Response<ApiResponse<List<Kategori>>>

    @POST("api/categories")
    suspend fun tambahKategori(@Body body: KategoriRequest): Response<ApiResponse<Kategori>>

    @PUT("api/categories/{id}")
    suspend fun ubahKategori(@Path("id") id: Int, @Body body: KategoriRequest): Response<ApiResponse<Kategori>>

    @DELETE("api/categories/{id}")
    suspend fun hapusKategori(@Path("id") id: Int): Response<ApiResponse<Any>>

    // ---------- Spesies
    @GET("api/species")
    suspend fun daftarSpesies(
        @Query("search") cari: String?,
        @Query("category_id") kategoriId: Int?,
        @Query("status_konservasi") status: String?,
        @Query("page") halaman: Int,
        @Query("limit") batas: Int
    ): Response<ApiResponse<List<Spesies>>>

    @GET("api/species/{id}")
    suspend fun detailSpesies(@Path("id") id: Int): Response<ApiResponse<Spesies>>

    @Multipart
    @POST("api/species")
    suspend fun tambahSpesies(
        @PartMap data: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part foto: MultipartBody.Part?
    ): Response<ApiResponse<Spesies>>

    @Multipart
    @PUT("api/species/{id}")
    suspend fun ubahSpesies(
        @Path("id") id: Int,
        @PartMap data: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part foto: MultipartBody.Part?
    ): Response<ApiResponse<Spesies>>

    @DELETE("api/species/{id}")
    suspend fun hapusSpesies(@Path("id") id: Int): Response<ApiResponse<Any>>

    // ---------- Lokasi
    @GET("api/locations")
    suspend fun daftarLokasi(
        @Query("search") cari: String?,
        @Query("page") halaman: Int,
        @Query("limit") batas: Int
    ): Response<ApiResponse<List<Lokasi>>>

    @GET("api/locations/{id}")
    suspend fun detailLokasi(@Path("id") id: Int): Response<ApiResponse<Lokasi>>

    @POST("api/locations")
    suspend fun tambahLokasi(@Body body: LokasiRequest): Response<ApiResponse<Lokasi>>

    @PUT("api/locations/{id}")
    suspend fun ubahLokasi(@Path("id") id: Int, @Body body: LokasiRequest): Response<ApiResponse<Lokasi>>

    @DELETE("api/locations/{id}")
    suspend fun hapusLokasi(@Path("id") id: Int): Response<ApiResponse<Any>>

    // ---------- Observasi
    @GET("api/observations")
    suspend fun daftarObservasi(@QueryMap filter: Map<String, String>): Response<ApiResponse<List<Observasi>>>

    @GET("api/observations/{id}")
    suspend fun detailObservasi(@Path("id") id: Int): Response<ApiResponse<Observasi>>

    @POST("api/observations")
    suspend fun tambahObservasi(@Body body: ObservasiRequest): Response<ApiResponse<Observasi>>

    @PUT("api/observations/{id}")
    suspend fun ubahObservasi(@Path("id") id: Int, @Body body: ObservasiRequest): Response<ApiResponse<Observasi>>

    @DELETE("api/observations/{id}")
    suspend fun hapusObservasi(@Path("id") id: Int): Response<ApiResponse<Any>>

    @PATCH("api/observations/{id}/validation")
    suspend fun validasiObservasi(@Path("id") id: Int, @Body body: ValidasiRequest): Response<ApiResponse<Observasi>>

    // ---------- Foto observasi
    @Multipart
    @POST("api/observations/{id}/photos")
    suspend fun unggahFoto(
        @Path("id") id: Int,
        @Part("keterangan") keterangan: RequestBody,
        @Part foto: List<MultipartBody.Part>
    ): Response<ApiResponse<List<FotoObservasi>>>

    @GET("api/photos")
    suspend fun daftarFoto(
        @Query("search") cari: String?,
        @Query("page") halaman: Int,
        @Query("limit") batas: Int
    ): Response<ApiResponse<List<FotoObservasi>>>

    @PUT("api/photos/{id}")
    suspend fun ubahKeteranganFoto(@Path("id") id: Int, @Body body: KeteranganRequest): Response<ApiResponse<FotoObservasi>>

    @DELETE("api/photos/{id}")
    suspend fun hapusFoto(@Path("id") id: Int): Response<ApiResponse<Any>>

    // ---------- Peta dan laporan
    @GET("api/map/points")
    suspend fun titikPeta(
        @Query("category_id") kategoriId: Int?,
        @Query("species_id") spesiesId: Int?
    ): Response<ApiResponse<List<TitikPeta>>>

    @GET("api/reports/summary")
    suspend fun ringkasan(): Response<ApiResponse<RingkasanLaporan>>

    @GET("api/reports/species-per-category")
    suspend fun spesiesPerKategori(): Response<ApiResponse<List<SpesiesPerKategori>>>

    @GET("api/reports/observations-per-month")
    suspend fun observasiPerBulan(@Query("year") tahun: Int): Response<ApiResponse<ObservasiPerBulan>>

    @GET("api/reports/top-species")
    suspend fun spesiesTeratas(@Query("limit") batas: Int): Response<ApiResponse<List<SpesiesTeratas>>>
}
