package com.projeto.controller;

import com.projeto.model.Movie;
import com.projeto.service.MovieService;
import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.regex.Pattern;

public class MovieController implements HttpHandler {
    private final MovieService movieService = new MovieService();
    private final Gson gson = new Gson();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        try {
            if ("GET".equals(method)) {
                if (Pattern.matches("/api/movies/\\d+", path)) {
                    Long id = Long.parseLong(path.split("/")[3]);
                    getById(exchange, id);
                } else {
                    getAll(exchange);
                }
            } else if ("POST".equals(method)) {
                create(exchange);
            } else {
                sendResponse(exchange, 405, "Method Not Allowed");
            }
        } catch (Exception e) {
            e.printStackTrace();
            sendResponse(exchange, 500, "Internal Error: " + e.getMessage());
        }
    }

    private void getAll(HttpExchange exchange) throws Exception {
        String json = gson.toJson(movieService.getAllMovies());
        sendResponse(exchange, 200, json);
    }

    private void getById(HttpExchange exchange, Long id) throws Exception {
        Optional<Movie> movie = movieService.getMovieById(id);
        if (movie.isPresent()) {
            sendResponse(exchange, 200, gson.toJson(movie.get()));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Movie not found\"}");
        }
    }

    private void create(HttpExchange exchange) throws Exception {
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        Movie movie = gson.fromJson(body, Movie.class);
        Movie saved = movieService.createMovie(movie);
        sendResponse(exchange, 201, gson.toJson(saved));
    }

    private void sendResponse(HttpExchange exchange, int status, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}