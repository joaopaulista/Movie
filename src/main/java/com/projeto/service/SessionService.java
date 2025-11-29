package com.projeto.service;

import com.projeto.model.Session;
import com.projeto.repository.MovieRepository;
import com.projeto.repository.SessionRepository;

import java.sql.SQLException;
import java.util.List;

public class SessionService {
    private final SessionRepository sessionRepository = new SessionRepository();
    private final MovieRepository movieRepository = new MovieRepository();

    public Session createSession(Session session) throws SQLException {
        if (session.getMovieId() == null) {
            throw new IllegalArgumentException("Movie ID is required");
        }
        // Regra de negócio: Verificar se o filme existe antes de criar sessão
        if (movieRepository.findById(session.getMovieId()).isEmpty()) {
            throw new IllegalArgumentException("Invalid Movie ID: Movie not found");
        }
        return sessionRepository.save(session);
    }

    public List<Session> getAllSessions() throws SQLException {
        return sessionRepository.findAll();
    }
}