package com.projeto.repository;

import com.projeto.database.DatabaseConnection;
import com.projeto.model.Session;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SessionRepository implements GenericRepository<Session> {

    @Override
    public Session save(Session session) throws SQLException {
        String sql = "INSERT INTO session (room, start_time, movie_id) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, session.getRoom());
            pstmt.setString(2, session.getStartTime());
            pstmt.setLong(3, session.getMovieId());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) session.setId(rs.getLong(1));
            }
        }
        return session;
    }

    @Override
    public List<Session> findAll() throws SQLException {
        List<Session> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM session")) {
            while (rs.next()) list.add(mapResultSet(rs));
        }
        return list;
    }

    public List<Session> findByMovieId(Long movieId) throws SQLException {
        List<Session> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM session WHERE movie_id = ?")) {
            pstmt.setLong(1, movieId);
            try(ResultSet rs = pstmt.executeQuery()){
                while (rs.next()) list.add(mapResultSet(rs));
            }
        }
        return list;
    }

    @Override
    public Optional<Session> findById(Long id) throws SQLException {
        return Optional.empty(); // Omitted for brevity
    }

    private Session mapResultSet(ResultSet rs) throws SQLException {
        Session s = Session.builder()
                .room(rs.getString("room"))
                .startTime(rs.getString("start_time"))
                .movieId(rs.getLong("movie_id"))
                .build();
        s.setId(rs.getLong("id"));
        return s;
    }
}