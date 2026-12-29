# League Stats Tracker

Aplikacja mobilna na platformy **Android** oraz **iOS** pozwalająca wyszukać dowolne konto **League of Legends** po Riot ID (`Nazwa#TAG`) oraz regionie, a następnie wyświetlić jego rangi, historię ostatnich gier oraz interaktywne wykresy formy.

Projekt realizowany w ramach przedmiotu **Systemy Mobilne**.

---

## Cel aplikacji

Gracz korzysta z aplikacji, gdy chce szybko sprawdzić na telefonie swoją lub czyjąś aktualną formę, bilans wygranych oraz historię meczów bez minimalizowania gry i uruchamiania ciężkiej przeglądarki w tle. Statystyki pomagają m.in. w analizie matchupów i sprawdzeniu, na jakie postacie w drużynie przeciwnej gracz ma niski procent wygranych (np. do podjęcia decyzji o banie w kolejnym meczu).

---

## Główne funkcjonalności i wymagania projektowe

Obie wersje aplikacji (Android i iOS) realizują ten sam zestaw funkcjonalności:

| Obszar | Android | iOS | Przeznaczenie |
| :--- | :--- | :--- | :--- |
| **Sensor (Aparat + OCR)** | Aparat + Google ML Kit Text Recognition | Aparat + Apple Vision | Zrobienie zdjęcia nicku gracza i automatyczne uzupełnienie pola wyszukiwarki (ułatwienie przy nickach ze znakami specjalnymi). |
| **Wykresy (Biblioteka zewn.)** | MPAndroidChart | DGCharts | Interaktywne wykresy procentu wygranych (win rate), KDA oraz postępu w randze / punktach LP. |
| **Obrazy (Biblioteka zewn.)** | Coil | Kingfisher | Pobieranie i cache'owanie ikon postaci, awatarów i przedmiotów z Data Dragon. |
| **API (Połączenie sieciowe)** | Riot Games REST API + Data Dragon | Riot Games REST API + Data Dragon | Zamiana Riot ID + regionu na `PUUID`, a następnie pobieranie danych profilu, dywizji i historii meczów w formacie JSON. |

---

## Planowany przepływ użytkownika (scenariusz prezentacji)

1. **Wykrycie nicku ze zdjęcia (OCR)** — w widoku wyszukiwarki użytkownik wybiera opcję skanowania aparatem, robi zdjęcie nicku gracza, a rozpoznany tekst automatycznie trafia do pola wyszukiwania.
2. **Wyszukanie konta przez Riot Games API** — podanie Riot ID (`gameName#tagLine`) oraz regionu i pobranie statystyk profilu.
3. **Karta profilu, ranga i wykresy formy** — wyświetlenie aktualnej dywizji, poziomu konta, najczęściej granych bohaterów oraz wykresów win rate i KDA.
4. **Przegląd historii ostatnich gier** — przewijana lista ostatnich meczów z możliwością wejścia w szczegóły wybranej rozgrywki (statystyki graczy, przedmioty, KDA).

---

## Struktura repozytorium

```text
league-stats-tracker/
├── android/          # Aplikacja Android (Kotlin)
├── ios/              # Aplikacja iOS (Swift)
├── .gitignore
└── README.md
```

---

## Konfiguracja API

Aplikacja korzysta z **Riot Games REST API**. Klucz API można wygenerować w [Riot Developer Portal](https://developer.riotgames.com/).

- **Android:** `RIOT_API_KEY=...` w pliku `android/local.properties`
- **iOS:** `RIOT_API_KEY = ...` w pliku `ios/Secrets.xcconfig`

