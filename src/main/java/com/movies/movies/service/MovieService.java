package com.movies.movies.service;

import com.movies.movies.model.Movie;
import com.movies.movies.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class MovieService {
    private final MovieRepository repository;

    public MovieService(MovieRepository repository){
        this.repository = repository;
    }

    public Movie save(Movie movie){
        return repository.save(movie);
    }

    public List<Movie> findAll() {
        return repository.findAll();
    }

    public Optional<Movie> findById(Long id) {
        return repository.findById(id);
    }

    public Movie markAsWatched(Long id) {
        Movie movie = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        movie.setWatched(true);
        return repository.save(movie);
    }

    public Movie rateMovie(Long id, int rating) {
        boolean isValidRate =  1 <= rating && rating <= 5;
        if (!isValidRate)
            throw new IllegalArgumentException("Rating must be between 1 and 5");

        Movie movie = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        movie.setRating(rating);
        return repository.save(movie);
    }


}
