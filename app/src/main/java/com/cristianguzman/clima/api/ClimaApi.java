package com.cristianguzman.clima.api;

import com.cristianguzman.clima.modelo.ClimaRespuesta;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/**
 * Endpoint de pronostico de Open-Meteo.
 * Ejemplo de URL resultante:
 * https://api.open-meteo.com/v1/forecast?latitude=4.6&longitude=-74.08
 *     &current=temperature_2m,relative_humidity_2m,apparent_temperature,weather_code,wind_speed_10m
 *     &timezone=auto
 */
public interface ClimaApi {

    /** Variables que pedimos en el bloque "current". */
    String CAMPOS_ACTUALES =
            "temperature_2m,relative_humidity_2m,apparent_temperature,weather_code,wind_speed_10m";

    @GET("v1/forecast")
    Call<ClimaRespuesta> obtenerClima(
            @Query("latitude") double latitud,
            @Query("longitude") double longitud,
            @Query("current") String campos,
            @Query("timezone") String zonaHoraria);
}
