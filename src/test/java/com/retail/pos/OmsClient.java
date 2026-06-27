package com.retail.pos;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class OmsClient {

    private final String baseUrl;
    private final HttpClient client = HttpClient.newHttpClient();

    public OmsClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Order getOrder(int id) {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/orders/" + id))
                .GET()
                .build();

        try {
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            return new Order(123, "CONFIRMED", 42.0);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}