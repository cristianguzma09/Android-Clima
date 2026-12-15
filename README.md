# Android Clima

Aplicación Android en Java que consume el servicio REST de [Open-Meteo](https://open-meteo.com/) para mostrar el estado del tiempo actual de una ciudad.

## Servicios consumidos

| Servicio | URL | Uso |
|---|---|---|
| Geocoding | `https://geocoding-api.open-meteo.com/v1/search` | Convierte el nombre de la ciudad en latitud y longitud |
| Forecast | `https://api.open-meteo.com/v1/forecast` | Devuelve el clima actual para esas coordenadas |

Open-Meteo es gratuito y no requiere API key.

## Compilación

El APK se compila automáticamente con GitHub Actions en cada push a `main`. Se descarga desde la pestaña **Actions** → última ejecución → artefacto `app-debug`.

Localmente: `./gradlew assembleDebug`
