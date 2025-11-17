# Conversor de Monedas en Java

Proyecto del desafío **ONE - Alura** para practicar:

- Programación Orientada a Objetos (POO)
- Consumo de API (ExchangeRate-API)
- Uso de `HttpClient`, `HttpRequest`, `HttpResponse`
- Uso de la biblioteca `Gson` para parsear JSON
- Interacción con el usuario por consola

## Funcionalidades

- Menú en consola con las siguientes conversiones:
    - USD ⇄ ARS
    - USD ⇄ BRL
    - USD ⇄ COP
    - USD ⇄ MXN (Peso mexicano)
- Loop hasta que el usuario elija salir.
- Llamadas a la API de tasas de cambio en tiempo real.

## Tecnologías Utilizadas

- Java 17
- Gson (2.10.1+)
- IntelliJ IDEA Community Edition
- ExchangeRate-API

## Cómo ejecutar

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/tu-usuario/conversor-monedas-java.git
    ```
2. Abrir el proyecto en IntelliJ (o tu IDE favorito).

3. Asegurarte de:
   - Tener Java 17 instalado o superior.
   - Agregar la dependencia de Gson (por Maven o .jar en lib).
4. Configurar tu API Key en `ApiExchangeRateClient.java`:
    ```
   private static final String API_KEY = "LA_API_KEY_VA_AQUI";
   ```
5. Ejecutar la clase `Main`.