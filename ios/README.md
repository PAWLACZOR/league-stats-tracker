# iOS — League Stats Tracker

Moduł aplikacji na platformę **iOS**.

## Planowany stack

- **Język:** Swift
- **Sensor / OCR:** Aparat + Apple Vision (`VNRecognizeTextRequest`)
- **Wykresy:** DGCharts
- **Ładowanie obrazów:** Kingfisher (ikony bohaterów, awatary, przedmioty z Data Dragon)
- **Sieć:** Riot Games REST API (JSON)

## Konfiguracja

Dodaj klucz Riot API w pliku `ios/Secrets.xcconfig`:

```xcconfig
RIOT_API_KEY = your_api_key_here
```
