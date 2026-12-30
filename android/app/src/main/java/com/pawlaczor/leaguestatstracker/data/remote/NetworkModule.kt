package com.pawlaczor.leaguestatstracker.data.remote

import com.pawlaczor.leaguestatstracker.BuildConfig
import com.pawlaczor.leaguestatstracker.data.repository.RiotRepository
import com.pawlaczor.leaguestatstracker.data.repository.RiotRepositoryImpl
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object NetworkModule {

    private const val RIOT_API_HOST_SUFFIX = ".api.riotgames.com"
    private const val RIOT_TOKEN_HEADER = "X-Riot-Token"
    private const val TIMEOUT_SECONDS = 15L

    private val riotAuthInterceptor = Interceptor { chain ->
        val original = chain.request()
        val apiKey = BuildConfig.RIOT_API_KEY
        val request = if (
            original.url.host.endsWith(RIOT_API_HOST_SUFFIX) &&
            apiKey.isNotBlank()
        ) {
            original.newBuilder()
                .header(RIOT_TOKEN_HEADER, apiKey)
                .build()
        } else {
            original
        }
        chain.proceed(request)
    }

    private val okHttpClient: OkHttpClient by lazy {
        val builder = OkHttpClient.Builder()
            .addInterceptor(riotAuthInterceptor)
            .connectTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .readTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .writeTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)

        if (BuildConfig.DEBUG) {
            val loggingInterceptor = HttpLoggingInterceptor().apply {
                redactHeader(RIOT_TOKEN_HEADER)
                level = HttpLoggingInterceptor.Level.BASIC
            }
            builder.addInterceptor(loggingInterceptor)
        }

        builder.build()
    }

    private val riotRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://europe.api.riotgames.com/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val dataDragonRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(DataDragonUrls.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val riotApiService: RiotApiService by lazy {
        riotRetrofit.create(RiotApiService::class.java)
    }

    val dataDragonApi: DataDragonApi by lazy {
        dataDragonRetrofit.create(DataDragonApi::class.java)
    }

    val riotRepository: RiotRepository by lazy {
        RiotRepositoryImpl(
            riotApi = riotApiService,
            dataDragonApi = dataDragonApi,
            apiKeyProvider = { BuildConfig.RIOT_API_KEY },
        )
    }
}
