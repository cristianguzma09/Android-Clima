package com.cristianguzman.clima.modelo;

import com.google.gson.annotations.SerializedName;

/**
 * Bloque "current" del Forecast. @SerializedName indica la clave del JSON
 * cuando queremos que el atributo Java tenga otro nombre.
 */
public class ClimaActual {

    @SerializedName("time")
    private String hora;

    @SerializedName("temperature_2m")
    private double temperatura;

    @SerializedName("apparent_temperature")
    private double sensacionTermica;

    @SerializedName("relative_humidity_2m")
    private int humedad;

    @SerializedName("wind_speed_10m")
    private double velocidadViento;

    @SerializedName("weather_code")
    private int codigoClima;

    public String getHora() {
        return hora;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getSensacionTermica() {
        return sensacionTermica;
    }

    public int getHumedad() {
        return humedad;
    }

    public double getVelocidadViento() {
        return velocidadViento;
    }

    public int getCodigoClima() {
        return codigoClima;
    }
}
