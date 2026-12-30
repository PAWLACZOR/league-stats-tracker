package com.pawlaczor.leaguestatstracker.data.repository

import com.pawlaczor.leaguestatstracker.data.model.RiotRegion

sealed class RiotApiException(
    message: String,
    cause: Throwable? = null,
) : Exception(message, cause) {

    class MissingApiKey : RiotApiException(
        "Brak klucza Riot API. Dodaj RIOT_API_KEY w pliku android/local.properties i przebuduj aplikację."
    )

    class AccountNotFound(riotId: String) : RiotApiException(
        "Nie znaleziono konta Riot o identyfikatorze $riotId."
    )

    class SummonerNotFoundInRegion(riotId: String, region: RiotRegion) : RiotApiException(
        "Znaleziono konto $riotId, ale nie ma ono profilu League of Legends na serwerze ${region.displayName}. Sprawdź wybrany region."
    )

    class UnauthorizedOrExpiredKey : RiotApiException(
        "Klucz Riot API jest nieprawidłowy lub wygasł (HTTP 401/403). Wygeneruj nowy klucz w Riot Developer Portal."
    )

    class RateLimited(retryAfterSeconds: Long?) : RiotApiException(
        if (retryAfterSeconds != null && retryAfterSeconds > 0) {
            "Przekroczono limit zapytań Riot API (HTTP 429). Spróbuj ponownie za $retryAfterSeconds s."
        } else {
            "Przekroczono limit zapytań Riot API (HTTP 429). Odczekaj chwilę i spróbuj ponownie."
        }
    )

    class NetworkError(cause: Throwable) : RiotApiException(
        "Brak połączenia z internetem lub serwer Riot API nie odpowiada.",
        cause,
    )

    class ServerError(val code: Int) : RiotApiException(
        "Błąd serwera Riot API (HTTP $code). Spróbuj ponownie za chwilę."
    )
}
