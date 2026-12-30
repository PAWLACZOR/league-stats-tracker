package com.pawlaczor.leaguestatstracker.data.repository

import com.pawlaczor.leaguestatstracker.data.model.LeagueEntryDto
import com.pawlaczor.leaguestatstracker.data.model.PlayerProfile
import com.pawlaczor.leaguestatstracker.data.model.RankInfo
import com.pawlaczor.leaguestatstracker.data.model.RankedQueue
import com.pawlaczor.leaguestatstracker.data.model.RiotRegion
import com.pawlaczor.leaguestatstracker.data.remote.DataDragonApi
import com.pawlaczor.leaguestatstracker.data.remote.DataDragonUrls
import com.pawlaczor.leaguestatstracker.data.remote.RiotApiService
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import retrofit2.HttpException
import java.io.IOException

interface RiotRepository {
    suspend fun getPlayerProfile(
        gameName: String,
        tagLine: String,
        region: RiotRegion,
    ): PlayerProfile
}

class RiotRepositoryImpl(
    private val riotApi: RiotApiService,
    private val dataDragonApi: DataDragonApi,
    private val apiKeyProvider: () -> String,
) : RiotRepository {

    @Volatile
    private var cachedDataDragonVersion: String? = null

    override suspend fun getPlayerProfile(
        gameName: String,
        tagLine: String,
        region: RiotRegion,
    ): PlayerProfile = coroutineScope {
        if (apiKeyProvider().isBlank()) {
            throw RiotApiException.MissingApiKey()
        }

        val cleanName = gameName.trim()
        val cleanTag = tagLine.trim().removePrefix("#")
        val requestedRiotId = "$cleanName#$cleanTag"

        val account = executeRiotCall(
            onNotFound = { RiotApiException.AccountNotFound(requestedRiotId) },
        ) {
            riotApi.getAccountByRiotId(
                RiotApiService.accountByRiotIdUrl(region, cleanName, cleanTag)
            )
        }

        val resolvedGameName = account.gameName?.takeIf { it.isNotBlank() } ?: cleanName
        val resolvedTagLine = account.tagLine?.takeIf { it.isNotBlank() } ?: cleanTag
        val resolvedRiotId = "$resolvedGameName#$resolvedTagLine"

        val summonerDeferred = async {
            executeRiotCall(
                onNotFound = { RiotApiException.SummonerNotFoundInRegion(resolvedRiotId, region) },
            ) {
                riotApi.getSummonerByPuuid(
                    RiotApiService.summonerByPuuidUrl(region, account.puuid)
                )
            }
        }

        val leagueEntriesDeferred = async {
            try {
                executeRiotCall(
                    onNotFound = { null },
                ) {
                    riotApi.getLeagueEntriesByPuuid(
                        RiotApiService.leagueEntriesByPuuidUrl(region, account.puuid)
                    )
                }
            } catch (e: HttpException) {
                if (e.code() == 404) emptyList() else throw mapHttpException(e)
            }
        }

        val ddVersionDeferred = async {
            resolveDataDragonVersion()
        }

        val summoner = summonerDeferred.await()
        val leagueEntries = leagueEntriesDeferred.await()
        val ddVersion = ddVersionDeferred.await()

        val soloRank = leagueEntries
            .firstOrNull { it.queueType == RankedQueue.SOLO_DUO.apiKey }
            ?.toRankInfo(RankedQueue.SOLO_DUO)

        val flexRank = leagueEntries
            .firstOrNull { it.queueType == RankedQueue.FLEX.apiKey }
            ?.toRankInfo(RankedQueue.FLEX)

        PlayerProfile(
            puuid = account.puuid,
            gameName = resolvedGameName,
            tagLine = resolvedTagLine,
            region = region,
            summonerLevel = summoner.summonerLevel,
            profileIconId = summoner.profileIconId,
            profileIconUrl = DataDragonUrls.profileIconUrl(ddVersion, summoner.profileIconId),
            dataDragonVersion = ddVersion,
            soloRank = soloRank,
            flexRank = flexRank,
        )
    }

    private suspend fun resolveDataDragonVersion(): String {
        cachedDataDragonVersion?.let { return it }
        return try {
            val latest = dataDragonApi.getVersions().firstOrNull()?.takeIf { it.isNotBlank() }
                ?: DataDragonUrls.FALLBACK_VERSION
            cachedDataDragonVersion = latest
            latest
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            DataDragonUrls.FALLBACK_VERSION
        }
    }

    private suspend inline fun <T> executeRiotCall(
        crossinline onNotFound: () -> RiotApiException?,
        crossinline block: suspend () -> T,
    ): T {
        return try {
            block()
        } catch (e: CancellationException) {
            throw e
        } catch (e: RiotApiException) {
            throw e
        } catch (e: HttpException) {
            if (e.code() == 404) {
                val mapped = onNotFound()
                if (mapped != null) throw mapped else throw e
            }
            throw mapHttpException(e)
        } catch (e: IOException) {
            throw RiotApiException.NetworkError(e)
        }
    }

    private fun mapHttpException(e: HttpException): RiotApiException {
        return when (e.code()) {
            401, 403 -> RiotApiException.UnauthorizedOrExpiredKey()
            429 -> {
                val retryAfter = e.response()?.headers()?.get("Retry-After")?.toLongOrNull()
                RiotApiException.RateLimited(retryAfter)
            }
            else -> RiotApiException.ServerError(e.code())
        }
    }

    private fun LeagueEntryDto.toRankInfo(queue: RankedQueue): RankInfo? {
        if (tier.isBlank()) return null
        return RankInfo(
            queue = queue,
            tier = tier,
            division = rank,
            leaguePoints = leaguePoints,
            wins = wins,
            losses = losses,
            hotStreak = hotStreak,
        )
    }
}
