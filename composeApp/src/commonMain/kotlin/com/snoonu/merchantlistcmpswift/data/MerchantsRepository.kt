package com.snoonu.merchantlistcmpswift.data

import com.snoonu.merchantlistcmpswift.data.dto.MerchantDto
import com.snoonu.merchantlistcmpswift.data.dto.MerchantResponseWrapper
import com.snoonu.merchantlistcmpswift.domain.MerchantModel
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.compression.ContentEncoding
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val exception: Throwable) : Result<Nothing>()
}

interface MerchantsRepository {
    suspend fun fetchMerchants(): List<MerchantModel>
}

class KtorMerchantsRepository(
    private val client: HttpClient = HttpClient {
        install(ContentEncoding) {
            gzip()
            deflate()
        }
        install(ContentNegotiation) {
            json(
                Json {
                    isLenient = true
                    explicitNulls = false
                    ignoreUnknownKeys = true
                    encodeDefaults = true
                    coerceInputValues = true
                }
            )
        }
    }
) : MerchantsRepository {

    private val url =
        "https://admin.snoonu.com/api/v5/merchants?category_id=62&has_drivethru=false&has_takeaway=false&include_sliders=true&is_favorite_merchant=false&is_free_delivery=false&is_subcategory=false&is_top_rated=false&page=1&price_range=0&slider_page_size=5&sort_by=recommended_desc"

    override suspend fun fetchMerchants(): List<MerchantModel> {
        return try {
            val response = client.get(url) {
                header("language", "en")
                header("latitude", "25.365574724232726")
                header("longitude", "51.54725966743162")

            }.body<MerchantResponseWrapper>()

            val list: List<MerchantDto> = response.data
            return list.map { it.toUi() }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    private fun MerchantDto.toUi(): MerchantModel = MerchantModel(
        id = id,
        name = englishName ?: name ?: "",
        logo = imageUrl ?: "",
        tags = tags ?: emptyList(),
        rating = rating?.toDoubleOrNull() ?: 0.0
    )
}