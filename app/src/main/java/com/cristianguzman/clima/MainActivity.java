package com.cristianguzman.clima;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.cristianguzman.clima.api.ClimaApi;
import com.cristianguzman.clima.api.RetrofitCliente;
import com.cristianguzman.clima.modelo.Ciudad;
import com.cristianguzman.clima.modelo.ClimaActual;
import com.cristianguzman.clima.modelo.ClimaRespuesta;
import com.cristianguzman.clima.modelo.GeocodingRespuesta;
import com.google.android.material.card.MaterialCardView;

import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Pantalla principal: al presionar "Leer REST" consulta el servicio REST de Open-Meteo
 * y muestra el estado del tiempo de la ciudad escrita.
 *
 * Flujo: 1) Geocoding: nombre de ciudad -> latitud/longitud
 *        2) Forecast: latitud/longitud -> clima actual
 */
public class MainActivity extends BaseActivity {

    private EditText etCiudad;
    private Button btnLeerRest;
    private ProgressBar progreso;
    private TextView tvError;
    private MaterialCardView cardClima;
    private TextView tvCiudad, tvTemperatura, tvDescripcion, tvSensacion, tvHumedad, tvViento, tvHora;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        configurarPantalla(false);

        etCiudad = findViewById(R.id.etCiudad);
        btnLeerRest = findViewById(R.id.btnLeerRest);
        progreso = findViewById(R.id.progreso);
        tvError = findViewById(R.id.tvError);
        cardClima = findViewById(R.id.cardClima);
        tvCiudad = findViewById(R.id.tvCiudad);
        tvTemperatura = findViewById(R.id.tvTemperatura);
        tvDescripcion = findViewById(R.id.tvDescripcion);
        tvSensacion = findViewById(R.id.tvSensacion);
        tvHumedad = findViewById(R.id.tvHumedad);
        tvViento = findViewById(R.id.tvViento);
        tvHora = findViewById(R.id.tvHora);

        btnLeerRest.setOnClickListener(v -> leerRest());
        // La tecla "buscar" del teclado hace lo mismo que el boton
        etCiudad.setOnEditorActionListener((v, accion, evento) -> {
            if (accion == EditorInfo.IME_ACTION_SEARCH) {
                leerRest();
                return true;
            }
            return false;
        });
    }

    /** Paso 1: buscar la ciudad para obtener sus coordenadas. */
    private void leerRest() {
        String nombre = etCiudad.getText().toString().trim();
        if (TextUtils.isEmpty(nombre)) {
            etCiudad.setError(getString(R.string.error_ciudad_vacia));
            return;
        }
        ocultarTeclado();
        mostrarCargando();

        // enqueue() hace la peticion en un hilo secundario y llama al Callback en el hilo principal.
        // Asi la interfaz no se congela y podemos tocar las vistas en onResponse/onFailure.
        RetrofitCliente.getGeocodingApi()
                .buscarCiudad(nombre, 1, "es")
                .enqueue(new Callback<GeocodingRespuesta>() {
                    @Override
                    public void onResponse(@NonNull Call<GeocodingRespuesta> call,
                                           @NonNull Response<GeocodingRespuesta> response) {
                        // onResponse = el servidor respondio, pero puede ser un error HTTP (404, 500...)
                        if (!response.isSuccessful() || response.body() == null) {
                            mostrarError(getString(R.string.error_servidor, response.code()));
                            return;
                        }
                        if (response.body().getResults() == null
                                || response.body().getResults().isEmpty()) {
                            mostrarError(getString(R.string.error_ciudad_no_encontrada, nombre));
                            return;
                        }
                        consultarClima(response.body().getResults().get(0));
                    }

                    @Override
                    public void onFailure(@NonNull Call<GeocodingRespuesta> call, @NonNull Throwable t) {
                        // onFailure = no hubo respuesta (sin internet, timeout, JSON invalido...)
                        mostrarError(getString(R.string.error_conexion));
                    }
                });
    }

    /** Paso 2: con las coordenadas, pedir el clima actual. */
    private void consultarClima(Ciudad ciudad) {
        RetrofitCliente.getClimaApi()
                .obtenerClima(ciudad.getLatitude(), ciudad.getLongitude(),
                        ClimaApi.CAMPOS_ACTUALES, "auto")
                .enqueue(new Callback<ClimaRespuesta>() {
                    @Override
                    public void onResponse(@NonNull Call<ClimaRespuesta> call,
                                           @NonNull Response<ClimaRespuesta> response) {
                        if (!response.isSuccessful() || response.body() == null
                                || response.body().getActual() == null) {
                            mostrarError(getString(R.string.error_servidor, response.code()));
                            return;
                        }
                        mostrarClima(ciudad, response.body().getActual());
                    }

                    @Override
                    public void onFailure(@NonNull Call<ClimaRespuesta> call, @NonNull Throwable t) {
                        mostrarError(getString(R.string.error_conexion));
                    }
                });
    }

    private void mostrarClima(Ciudad ciudad, ClimaActual clima) {
        progreso.setVisibility(View.GONE);
        btnLeerRest.setEnabled(true);
        cardClima.setVisibility(View.VISIBLE);

        String lugar = ciudad.getName();
        if (ciudad.getAdmin1() != null && !ciudad.getAdmin1().equals(ciudad.getName())) {
            lugar += ", " + ciudad.getAdmin1();
        }
        if (ciudad.getCountry() != null) {
            lugar += "\n" + ciudad.getCountry();
        }

        tvCiudad.setText(lugar);
        tvTemperatura.setText(String.format(Locale.getDefault(),
                getString(R.string.formato_temperatura), clima.getTemperatura()));
        tvDescripcion.setText(CodigoClima.descripcion(clima.getCodigoClima()));
        tvSensacion.setText(String.format(Locale.getDefault(),
                getString(R.string.label_sensacion), clima.getSensacionTermica()));
        tvHumedad.setText(getString(R.string.label_humedad, clima.getHumedad()));
        tvViento.setText(String.format(Locale.getDefault(),
                getString(R.string.label_viento), clima.getVelocidadViento()));
        // "2026-12-14T19:45" -> "2026-12-14 19:45"
        tvHora.setText(getString(R.string.label_hora, clima.getHora().replace('T', ' ')));
    }

    private void mostrarCargando() {
        progreso.setVisibility(View.VISIBLE);
        btnLeerRest.setEnabled(false);
        tvError.setVisibility(View.GONE);
        cardClima.setVisibility(View.GONE);
    }

    private void mostrarError(String mensaje) {
        progreso.setVisibility(View.GONE);
        btnLeerRest.setEnabled(true);
        tvError.setText(mensaje);
        tvError.setVisibility(View.VISIBLE);
    }

    private void ocultarTeclado() {
        InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(etCiudad.getWindowToken(), 0);
    }
}
