package com.pawlaczor.leaguestatstracker.data.remote

import retrofit2.http.GET

interface DataDragonApi {

    @GET("api/versions.json")
    suspend fun getVersions(): List<String>
}

object DataDragonUrls {
    const val BASE_URL = "https://ddragon.leagueoflegends.com/"
    const val FALLBACK_VERSION = "16.1.1"

    fun profileIconUrl(version: String, profileIconId: Int): String =
        "${BASE_URL}cdn/$version/img/profileicon/$profileIconId.png"

    fun championIconUrl(version: String, championName: String): String =
        "${BASE_URL}cdn/$version/img/champion/$championName.png"

    fun itemIconUrl(version: String, itemId: Int): String =
        "${BASE_URL}cdn/$version/img/item/$itemId.png"
}
