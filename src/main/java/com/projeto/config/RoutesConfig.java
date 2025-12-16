package com.projeto.config;

import com.projeto.controller.MovieController;
import com.projeto.controller.SessionController;
import com.sun.net.httpserver.HttpServer;

import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class RoutesConfig {

    public static void defineRoutes(HttpServer server) {

        server.createContext("/api/movies", new MovieController());
        server.createContext("/api/sessions", new SessionController());

        server.createContext("/", exchange -> {

            if (!exchange.getRequestURI().getPath().equals("/")) {
                String error = "404 Not Found";
                exchange.sendResponseHeaders(404, error.length());
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(error.getBytes());
                }
                return;
            }

            String response = "🍿 API Cinema rodando! Acesse /api/movies ou /api/sessions";
            exchange.sendResponseHeaders(200, response.getBytes(StandardCharsets.UTF_8).length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes(StandardCharsets.UTF_8));
            }
        });
    }
}