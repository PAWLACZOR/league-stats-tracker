package com.pawlaczor.leaguestatstracker.data.model

import com.google.gson.annotations.SerializedName

data class AccountDto(
    @SerializedName("puuid")
    val puuid: String,
    @SerializedName("gameName")
    val gameName: String? = null,
    @SerializedName("tagLine")
    val tagLine: String? = null,
)

data class SummonerDto(
    @SerializedName("puuid")
    val puuid: String,
    @SerializedName("profileIconId")
    val profileIconId: Int = 0,
    @SerializedName("revisionDate")
    val revisionDate: Long = 0L,
    @SerializedName("summonerLevel")
    val summonerLevel: Long = 0L,
)

data class LeagueEntryDto(
    @SerializedName("leagueId")
    val leagueId: String? = null,
    @SerializedName("puuid")
    val puuid: String? = null,
    @SerializedName("queueType")
    val queueType: String = "",
    @SerializedName("tier")
    val tier: String = "",
    @SerializedName("rank")
    val rank: String = "",
    @SerializedName("leaguePoints")
    val leaguePoints: Int = 0,
    @SerializedName("wins")
    val wins: Int = 0,
    @SerializedName("losses")
    val losses: Int = 0,
    @SerializedName("veteran")
    val veteran: Boolean = false,
    @SerializedName("inactive")
    val inactive: Boolean = false,
    @SerializedName("freshBlood")
    val freshBlood: Boolean = false,
    @SerializedName("hotStreak")
    val hotStreak: Boolean = false,
)
