package com.projeto.service;

import com.projeto.model.Movie;
import com.projeto.repository.MovieRepository;
import com.projeto.repository.SessionRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class MovieService {
    private final MovieRepository movieRepository = new MovieRepository();
    private final SessionRepository sessionRepository = new SessionRepository();

    public Movie createMovie(Movie movie) throws SQLException {
        if (movie.getTitle() == null || movie.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Title is required");
        }
        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies() throws SQLException {
        return movieRepository.findAll();
    }

    public Optional<Movie> getMovieById(Long id) throws SQLException {
        Optional<Movie> movieOpt = movieRepository.findById(id);
        // Regra de Negócio: Se encontrou o filme, carrega as sessões (Eager Loading manual)
        if (movieOpt.isPresent()) {
            Movie movie = movieOpt.get();
            movie.setSessions(sessionRepository.findByMovieId(id));
        }
        return movieOpt;
    }
}