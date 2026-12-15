package com.cristianguzman.clima.api;

import com.cristianguzman.clima.modelo.GeocodingRespuesta;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/**
 * Endpoint de Geocoding de Open-Meteo. Retrofit genera la implementacion de esta interfaz.
 * Ejemplo de URL resultante:
 * https://geocoding-api.open-meteo.com/v1/search?name=Bogota&count=1&language=es
 */
public interface GeocodingApi {

    @GET("v1/search")
    Call<GeocodingRespuesta> buscarCiudad(
            @Query("name") String nombre,
            @Query("count") int cantidad,
            @Query("language") String idioma);
}
