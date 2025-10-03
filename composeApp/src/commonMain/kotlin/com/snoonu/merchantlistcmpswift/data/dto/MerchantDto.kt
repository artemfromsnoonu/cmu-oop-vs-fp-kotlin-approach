package com.snoonu.merchantlistcmpswift.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MerchantResponseWrapper(
    @SerialName("success") val success: Boolean,
    @SerialName("merchant_data") val data: List<MerchantDto>
)

@Serializable
data class MerchantDto(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String? = null,
    @SerialName("english_name") val englishName: String? = null,
    @SerialName("image_url") val imageUrl: String? = null,
    @SerialName("tag") val tags: List<String>? = null,
    @SerialName("rating") val rating: String? = null,
)
