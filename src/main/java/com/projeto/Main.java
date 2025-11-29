package com.projeto;

import com.projeto.controller.MovieController;
import com.projeto.controller.SessionController;
import com.projeto.database.DatabaseConnection;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws IOException {
        // Inicializa Banco de Dados
        DatabaseConnection.initialize();

        // Cria Servidor HTTP
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Registra Rotas
        server.createContext("/api/movies", new MovieController());
        server.createContext("/api/sessions", new SessionController());

        // NOVA ROTA: Mensagem de boas-vindas na raiz "/" para não dar 404
        server.createContext("/", exchange -> {
            // Verifica se é exatamente a raiz "/" para não capturar outras rotas inexistentes
            if (!exchange.getRequestURI().getPath().equals("/")) {
                String error = "404 Not Found";
                exchange.sendResponseHeaders(404, error.length());
                try (OutputStream os = exchange.getResponseBody()) { os.write(error.getBytes()); }
                return;
            }

            String response = "🍿 API Cinema rodando! Acesse /api/movies ou /api/sessions";
            exchange.sendResponseHeaders(200, response.getBytes(StandardCharsets.UTF_8).length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes(StandardCharsets.UTF_8));
            }
        });

        server.setExecutor(null);
        System.out.println("Servidor rodando em http://localhost:8080/");
        server.start();
    }
}