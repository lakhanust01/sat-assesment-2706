package com.retail.oms;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.OutputStream;
import java.net.InetSocketAddress;

public class FakeOmsServer {


    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/orders/123", FakeOmsServer::handle);

        server.start();

        System.out.println("OMS running on port 8080");
    }

    private static void handle(HttpExchange exchange) {

        try {

            String json = """
                    {
                      "id":123,
                      "status":"CONFIRMED",
                      "total":42
                    }
                    """;

            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, json.length());

            OutputStream os = exchange.getResponseBody();
            os.write(json.getBytes());
            os.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}