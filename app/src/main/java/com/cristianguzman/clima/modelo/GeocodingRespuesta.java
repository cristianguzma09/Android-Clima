package com.cristianguzman.clima.modelo;

import java.util.List;

/**
 * Respuesta completa del Geocoding: { "results": [ {...}, {...} ] }
 * Si no encuentra la ciudad, "results" no viene en el JSON y queda en null.
 */
public class GeocodingRespuesta {

    private List<Ciudad> results;

    public List<Ciudad> getResults() {
        return results;
    }
}
