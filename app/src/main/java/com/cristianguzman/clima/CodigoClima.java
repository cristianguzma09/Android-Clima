package com.cristianguzman.clima;

/**
 * Traduce el codigo de clima WMO que devuelve Open-Meteo a un texto en espanol.
 */
public final class CodigoClima {

    private CodigoClima() {
    }

    public static String descripcion(int codigo) {
        switch (codigo) {
            case 0: return "Despejado ☀️";
            case 1: return "Mayormente despejado 🌤️";
            case 2: return "Parcialmente nublado ⛅";
            case 3: return "Nublado ☁️";
            case 45:
            case 48: return "Niebla 🌫️";
            case 51:
            case 53:
            case 55: return "Llovizna 🌦️";
            case 56:
            case 57: return "Llovizna helada 🌧️";
            case 61: return "Lluvia ligera 🌧️";
            case 63: return "Lluvia moderada 🌧️";
            case 65: return "Lluvia fuerte 🌧️";
            case 66:
            case 67: return "Lluvia helada 🌧️";
            case 71:
            case 73:
            case 75:
            case 77: return "Nieve ❄️";
            case 80:
            case 81:
            case 82: return "Chubascos 🌦️";
            case 85:
            case 86: return "Chubascos de nieve 🌨️";
            case 95: return "Tormenta ⛈️";
            case 96:
            case 99: return "Tormenta con granizo ⛈️";
            default: return "Código " + codigo;
        }
    }
}
