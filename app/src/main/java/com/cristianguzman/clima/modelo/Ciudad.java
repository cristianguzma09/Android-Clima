package com.cristianguzman.clima.modelo;

/**
 * Un resultado del servicio de Geocoding. Gson llena estos campos
 * automaticamente porque se llaman igual que las claves del JSON:
 * { "name": "Bogota", "latitude": 4.6, "longitude": -74.08, "country": "Colombia", "admin1": "Bogota D.C." }
 */
public class Ciudad {

    private String name;
    private double latitude;
    private double longitude;
    private String country;
    private String admin1;

    public String getName() {
        return name;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getCountry() {
        return country;
    }

    /** Departamento, estado o provincia. */
    public String getAdmin1() {
        return admin1;
    }
}
