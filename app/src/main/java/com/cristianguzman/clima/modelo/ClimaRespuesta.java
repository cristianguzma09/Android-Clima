package com.cristianguzman.clima.modelo;

import com.google.gson.annotations.SerializedName;

/**
 * Respuesta del Forecast: { "latitude": ..., "longitude": ..., "current": { ... } }
 * Solo mapeamos lo que usamos; Gson ignora el resto de claves.
 */
public class ClimaRespuesta {

    @SerializedName("current")
    private ClimaActual actual;

    public ClimaActual getActual() {
        return actual;
    }
}
