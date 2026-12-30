package com.pawlaczor.leaguestatstracker.data.remote

import com.pawlaczor.leaguestatstracker.data.model.AccountDto
import com.pawlaczor.leaguestatstracker.data.model.LeagueEntryDto
import com.pawlaczor.leaguestatstracker.data.model.RiotRegion
import com.pawlaczor.leaguestatstracker.data.model.SummonerDto
import okhttp3.HttpUrl
import retrofit2.http.GET
import retrofit2.http.Url

interface RiotApiService {

    @GET
    suspend fun getAccountByRiotId(@Url url: String): AccountDto

    @GET
    suspend fun getSummonerByPuuid(@Url url: String): SummonerDto

    @GET
    suspend fun getLeagueEntriesByPuuid(@Url url: String): List<LeagueEntryDto>

    companion object {
        fun accountByRiotIdUrl(
            region: RiotRegion,
            gameName: String,
            tagLine: String,
        ): String = HttpUrl.Builder()
            .scheme("https")
            .host(region.accountRoutingHost)
            .addPathSegments("riot/account/v1/accounts/by-riot-id")
            .addPathSegment(gameName)
            .addPathSegment(tagLine)
            .build()
            .toString()

        fun summonerByPuuidUrl(
            region: RiotRegion,
            puuid: String,
        ): String = HttpUrl.Builder()
            .scheme("https")
            .host(region.platformHost)
            .addPathSegments("lol/summoner/v4/summoners/by-puuid")
            .addPathSegment(puuid)
            .build()
            .toString()

        fun leagueEntriesByPuuidUrl(
            region: RiotRegion,
            puuid: String,
        ): String = HttpUrl.Builder()
            .scheme("https")
            .host(region.platformHost)
            .addPathSegments("lol/league/v4/entries/by-puuid")
            .addPathSegment(puuid)
            .build()
            .toString()
    }
}
