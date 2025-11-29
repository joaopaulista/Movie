package com.projeto.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:h2:mem:cinemadb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void initialize() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS movie (" +
                    "id IDENTITY PRIMARY KEY, " +
                    "title VARCHAR(255) NOT NULL, " +
                    "genre VARCHAR(100), " +
                    "duration_minutes INT)");

            stmt.execute("CREATE TABLE IF NOT EXISTS session (" +
                    "id IDENTITY PRIMARY KEY, " +
                    "room VARCHAR(100) NOT NULL, " +
                    "start_time VARCHAR(50), " +
                    "movie_id BIGINT, " +
                    "FOREIGN KEY (movie_id) REFERENCES movie(id))");

            System.out.println("✅ Banco de dados inicializado.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}