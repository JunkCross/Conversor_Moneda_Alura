package com.aluracursos.conversor;

import java.io.IOException;

public interface OperacionConversion {
    double ejecutar(double monto) throws IOException, InterruptedException;

    String getDescripcion();
}
