package com.pawlaczor.leaguestatstracker.data.model

import kotlin.math.roundToInt

enum class RankedQueue(val apiKey: String, val displayName: String) {
    SOLO_DUO("RANKED_SOLO_5x5", "Ranked Solo/Duo"),
    FLEX("RANKED_FLEX_SR", "Ranked Flex 5v5"),
}

data class RankInfo(
    val queue: RankedQueue,
    val tier: String,
    val division: String,
    val leaguePoints: Int,
    val wins: Int,
    val losses: Int,
    val hotStreak: Boolean,
) {
    val totalGames: Int
        get() = wins + losses

    val winRatePercent: Int
        get() = if (totalGames == 0) 0 else ((wins.toDouble() / totalGames) * 100.0).roundToInt()

    val formattedTier: String
        get() {
            val normalizedTier = tier.lowercase().replaceFirstChar { it.uppercase() }
            return if (tier.uppercase() in APEX_TIERS || division.isBlank()) {
                normalizedTier
            } else {
                "$normalizedTier $division"
            }
        }

    companion object {
        private val APEX_TIERS = setOf("MASTER", "GRANDMASTER", "CHALLENGER")
    }
}

data class PlayerProfile(
    val puuid: String,
    val gameName: String,
    val tagLine: String,
    val region: RiotRegion,
    val summonerLevel: Long,
    val profileIconId: Int,
    val profileIconUrl: String,
    val dataDragonVersion: String,
    val soloRank: RankInfo?,
    val flexRank: RankInfo?,
) {
    val riotId: String
        get() = "$gameName#$tagLine"
}
