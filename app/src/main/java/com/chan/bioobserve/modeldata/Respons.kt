package com.chan.bioobserve.modeldata

import com.google.gson.annotations.SerializedName

/** Format respons standar dari REST API: { success, message, data, meta } */
data class ApiResponse<T>(
    val success: Boolean = false,
    val message: String? = null,
    val data: T? = null,
    val meta: Meta? = null
)

data class Meta(
    val page: Int = 1,
    val limit: Int = 20,
    val total: Int = 0,
    @SerializedName("total_pages") val totalPages: Int = 1
)
