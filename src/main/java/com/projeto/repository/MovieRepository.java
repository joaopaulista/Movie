package com.projeto.repository;

import com.projeto.database.DatabaseConnection;
import com.projeto.model.Movie;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MovieRepository implements GenericRepository<Movie> {

    @Override
    public Movie save(Movie movie) throws SQLException {
        String sql = "INSERT INTO movie (title, genre, duration_minutes) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, movie.getTitle());
            pstmt.setString(2, movie.getGenre());
            pstmt.setInt(3, movie.getDurationMinutes());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) movie.setId(rs.getLong(1));
            }
        }
        return movie;
    }

    @Override
    public List<Movie> findAll() throws SQLException {
        List<Movie> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM movie")) {
            while (rs.next()) list.add(mapResultSet(rs));
        }
        return list;
    }

    @Override
    public Optional<Movie> findById(Long id) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM movie WHERE id = ?")) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return Optional.of(mapResultSet(rs));
            }
        }
        return Optional.empty();
    }

    private Movie mapResultSet(ResultSet rs) throws SQLException {
        Movie m = Movie.builder()
                .title(rs.getString("title"))
                .genre(rs.getString("genre"))
                .durationMinutes(rs.getInt("duration_minutes"))
                .build();
        m.setId(rs.getLong("id"));
        return m;
    }
}