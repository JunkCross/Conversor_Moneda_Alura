package com.aluracursos.conversor;

import java.io.IOException;
import java.util.Scanner;

public class AplicacionConversor {

    private final Scanner scanner;
    private final ApiExchangeRateClient apiClient;

    public AplicacionConversor() {
        this.scanner = new Scanner(System.in);
        this.apiClient = new ApiExchangeRateClient();
    }

    public void iniciar() {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion();
            procesarOpcion(opcion);
        } while (opcion != 9); // 9 = Salir

        System.out.println("Gracias por usar el conversor. ¡Hasta luego!");
    }

    private void mostrarMenu() {
        System.out.println("***************************************************");
        System.out.println("Sea bienvenido/a al conversor de moneda\n");
        System.out.println("1) Dólar (USD) => Peso argentino (ARS)");
        System.out.println("2) Peso argentino (ARS) => Dólar (USD)");
        System.out.println("3) Dólar (USD) => Real brasileño (BRL)");
        System.out.println("4) Real brasileño (BRL) => Dólar (USD)");
        System.out.println("5) Dólar (USD) => Peso colombiano (COP)");
        System.out.println("6) Peso colombiano (COP) => Dólar (USD)");
        System.out.println("7) Dólar (USD) => Peso mexicano (MXN)");
        System.out.println("8) Peso mexicano (MXN) => Dólar (USD)");
        System.out.println("9) Salir");
        System.out.println("Elije una opción:");
        System.out.println("***************************************************");
    }

    private int leerOpcion() {
        System.out.print("Opción: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Debes ingresar un número.");
            scanner.next(); // limpiar
        }
        return scanner.nextInt();
    }

    private void procesarOpcion(int opcion) {
        if (opcion == 9) {
            return;
        }

        OperacionConversion conversion = crearConversionDesdeOpcion(opcion);

        if (conversion == null) {
            System.out.println("Opción inválida. Intenta de nuevo.\n");
            return;
        }

        System.out.print("Ingresa el valor a convertir: ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Debes ingresar un número válido.");
            scanner.next();
        }
        double monto = scanner.nextDouble();

        try {
            double resultado = conversion.ejecutar(monto);
            System.out.printf("Resultado: %.2f (%s)\n\n", resultado,
                    ((ConversionMoneda) conversion).getMonedaDestino());
        } catch (IOException | InterruptedException e) {
            System.out.println("Error al realizar la conversión: " + e.getMessage());
        }
    }

    private OperacionConversion crearConversionDesdeOpcion(int opcion) {
        // Aquí es donde definimos los pares de monedas: ARS, BRL, COP, MXN, USD
        return switch (opcion) {
            case 1 -> new ConversionMoneda("USD", "ARS", apiClient);
            case 2 -> new ConversionMoneda("ARS", "USD", apiClient);
            case 3 -> new ConversionMoneda("USD", "BRL", apiClient);
            case 4 -> new ConversionMoneda("BRL", "USD", apiClient);
            case 5 -> new ConversionMoneda("USD", "COP", apiClient);
            case 6 -> new ConversionMoneda("COP", "USD", apiClient);
            case 7 -> new ConversionMoneda("USD", "MXN", apiClient); // agregado MXN
            case 8 -> new ConversionMoneda("MXN", "USD", apiClient); // agregado MXN
            default -> null;
        };
    }
}
