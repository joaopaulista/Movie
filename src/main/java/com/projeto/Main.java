package com.projeto;

import com.projeto.config.RoutesConfig;
import com.projeto.database.DatabaseConnection;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {

        DatabaseConnection.initialize();

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        RoutesConfig.defineRoutes(server);

    server.setExecutor(null);
        System.out.println("🚀 Servidor rodando em http://localhost:8080/");
        server.start();
    }
}