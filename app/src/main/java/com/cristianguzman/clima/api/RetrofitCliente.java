package com.cristianguzman.clima.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Crea los clientes Retrofit. Cada servicio de Open-Meteo tiene su propio dominio,
 * por eso hay dos URL base. Se crean una sola vez y se reutilizan (patron Singleton).
 */
public final class RetrofitCliente {

    private static final String URL_GEOCODING = "https://geocoding-api.open-meteo.com/";
    private static final String URL_CLIMA = "https://api.open-meteo.com/";

    private static GeocodingApi geocodingApi;
    private static ClimaApi climaApi;

    private RetrofitCliente() {
    }

    public static synchronized GeocodingApi getGeocodingApi() {
        if (geocodingApi == null) {
            geocodingApi = crear(URL_GEOCODING).create(GeocodingApi.class);
        }
        return geocodingApi;
    }

    public static synchronized ClimaApi getClimaApi() {
        if (climaApi == null) {
            climaApi = crear(URL_CLIMA).create(ClimaApi.class);
        }
        return climaApi;
    }

    private static Retrofit crear(String urlBase) {
        return new Retrofit.Builder()
                .baseUrl(urlBase)
                // Gson convierte el JSON de la respuesta en nuestras clases del paquete modelo
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }
}
