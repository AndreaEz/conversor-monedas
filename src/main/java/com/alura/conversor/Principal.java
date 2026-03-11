package com.alura.conversor;

import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        // PON TU LLAVE AQUÍ
        String apiKey = "63a6503c53995f89ee55b18c";

        while (opcion != 7) {
            System.out.println("******************************************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
            System.out.println("1) Dólar (USD) => Peso Argentino (ARS)");
            System.out.println("2) Peso Argentino (ARS) => Dólar (USD)");
            System.out.println("3) Dólar (USD) => Real Brasileño (BRL)");
            System.out.println("4) Real Brasileño (BRL) => Dólar (USD)");
            System.out.println("5) Dólar (USD) => Sol Peruano (PEN)");
            System.out.println("6) Sol Peruano (PEN) => Dólar (USD)");
            System.out.println("7) Salir");
            System.out.println("Elija una opción válida:");
            System.out.println("******************************************");

            opcion = teclado.nextInt();

            if (opcion >= 1 && opcion <= 6) {
                System.out.println("Ingrese el valor que deseas convertir:");
                double cantidad = teclado.nextDouble();

                String monedaBase = "";
                String monedaObjetivo = "";

                switch (opcion) {
                    case 1 -> { monedaBase = "USD"; monedaObjetivo = "ARS"; }
                    case 2 -> { monedaBase = "ARS"; monedaObjetivo = "USD"; }
                    case 3 -> { monedaBase = "USD"; monedaObjetivo = "BRL"; }
                    case 4 -> { monedaBase = "BRL"; monedaObjetivo = "USD"; }
                    case 5 -> { monedaBase = "USD"; monedaObjetivo = "PEN"; }
                    case 6 -> { monedaBase = "PEN"; monedaObjetivo = "USD"; }
                }

                String direccion = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/" + monedaBase;

                try {

                    HttpClient client = HttpClient.newHttpClient();
                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(URI.create(direccion))
                            .build();
                    HttpResponse<String> response = client
                            .send(request, HttpResponse.BodyHandlers.ofString());


                    String json = response.body();
                    Gson gson = new Gson();
                    MonedaAPI misMonedas = gson.fromJson(json, MonedaAPI.class);

                    double tasaDeCambio = misMonedas.conversion_rates().get(monedaObjetivo);
                    double resultado = cantidad * tasaDeCambio;

                    System.out.println("El valor " + cantidad + " [" + monedaBase + "] corresponde al valor final de =>>> " + resultado + " [" + monedaObjetivo + "]");
                    System.out.println("");

                } catch (IOException | InterruptedException e) {
                    System.out.println("Ocurrió un error al conectar con la API.");
                } catch (NullPointerException e) {
                    System.out.println("Error: No se encontró la tasa de cambio para " + monedaObjetivo);
                }

            } else if (opcion == 7) {
                System.out.println("Cerrando el conversor... ¡Gracias por usarlo!");
            } else {
                System.out.println("Opción no válida. Por favor, intenta de nuevo.");
            }
        }
        teclado.close();
    }
}