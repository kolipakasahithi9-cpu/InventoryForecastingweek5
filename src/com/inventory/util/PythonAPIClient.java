package com.inventory.util;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class PythonAPIClient {

    private static final String API_URL =
            "http://127.0.0.1:5000/forecast";

    public static String getForecast(
            int productId,
            double quantity,
            int days)
            throws IOException, InterruptedException {

        String json = String.format(
                "{\"product_id\":%d,\"quantity\":%.2f,\"days\":%d}",
                productId,
                quantity,
                days
        );

        HttpClient client =
                HttpClient.newHttpClient();

        HttpRequest request =
                HttpRequest.newBuilder()
                        .uri(URI.create(API_URL))
                        .header(
                                "Content-Type",
                                "application/json"
                        )
                        .POST(
                                HttpRequest.BodyPublishers
                                        .ofString(json)
                        )
                        .build();

        HttpResponse<String> response =
                client.send(
                        request,
                        HttpResponse.BodyHandlers
                                .ofString()
                );

        return response.body();
    }
}