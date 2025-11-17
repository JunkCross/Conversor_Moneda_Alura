package com.aluracursos.conversor;

import java.io.IOException;

public class ConversionMoneda implements OperacionConversion {

    private final String monedaOrigen;
    private final String monedaDestino;
    private final ApiExchangeRateClient apiClient;

    public ConversionMoneda(String monedaOrigen,
                            String monedaDestino,
                            ApiExchangeRateClient apiClient) {
        this.monedaOrigen = monedaOrigen;
        this.monedaDestino = monedaDestino;
        this.apiClient = apiClient;
    }

    @Override
    public double ejecutar(double monto) throws IOException, InterruptedException {
        double tasa = apiClient.obtenerTasa(monedaOrigen, monedaDestino);
        return monto * tasa;
    }

    @Override
    public String getDescripcion() {
        return monedaOrigen + " => " + monedaDestino;
    }

    public String getMonedaOrigen() {
        return monedaOrigen;
    }

    public String getMonedaDestino() {
        return monedaDestino;
    }
}
