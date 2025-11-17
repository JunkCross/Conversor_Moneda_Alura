package com.aluracursos.conversor;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiExchangeRateClient {

    // Cambia esto por tu propia API KEY
    private static final String API_KEY = "9ab86b6a8384a07d12a4099a";
    private static final String BASE_URL =
            "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/";

    private final HttpClient httpClient;
    private final Gson gson;

    public ApiExchangeRateClient() {
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    /**
     * Obtiene la tasa de conversión entre dos códigos de moneda, por ejemplo:
     * USD -> MXN, USD -> ARS, etc.
     */
    public double obtenerTasa(String monedaOrigen, String monedaDestino)
            throws IOException, InterruptedException {

        String url = BASE_URL + monedaOrigen + "/" + monedaDestino;

        // Construyendo la solicitud HTTP
        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        // Enviando la solicitud y obteniendo la respuesta
        HttpResponse<String> respuesta =
                httpClient.send(solicitud, HttpResponse.BodyHandlers.ofString());

        if (respuesta.statusCode() != 200) {
            throw new RuntimeException("Error al llamar a la API. Código: "
                    + respuesta.statusCode());
        }

        // Parseando el JSON con Gson
        JsonObject json = gson.fromJson(respuesta.body(), JsonObject.class);

        // La API trae la tasa en el campo "conversion_rate"
        return json.get("conversion_rate").getAsDouble();
    }
}
