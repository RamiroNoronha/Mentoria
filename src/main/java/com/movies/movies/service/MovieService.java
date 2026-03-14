package com.movies.movies.service;

import com.movies.movies.dto.MovieRequestDTO;
import com.movies.movies.dto.MovieResponseDTO;
import com.movies.movies.exception.ResourceNotFoundException;
import com.movies.movies.mapper.GenericMapper;
import com.movies.movies.model.Movie;
import com.movies.movies.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class MovieService {
    private final MovieRepository repository;
    private final GenericMapper<MovieRequestDTO, MovieResponseDTO, Movie> mapper;

    public MovieService(MovieRepository repository, GenericMapper<MovieRequestDTO, MovieResponseDTO, Movie> mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    public MovieResponseDTO save(MovieRequestDTO dto){

        if(repository.existsByTitle(dto.title())) throw new IllegalArgumentException("This movie is already in your list");

        Movie movie = mapper.fromDtoToModel(dto);
        Movie savedMovie = repository.save(movie);
         return mapper.fromModelToDto(savedMovie);
    }

    public List<MovieResponseDTO> findAll() {
         List<Movie> allMovies = repository.findAll();
        return allMovies.stream().map(mapper::fromModelToDto).toList();
    }

    public Optional<MovieResponseDTO> findById(Long id) {
        return repository.findById(id)
                .map(mapper::fromModelToDto);
    }

    public MovieResponseDTO markAsWatched(Long id) {
        Movie movie = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        movie.setWatched(true);
         repository.save(movie);
         return mapper.fromModelToDto(movie);
    }

    public MovieResponseDTO rateMovie(Long id, int rating) {
        Movie movie = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        movie.setRating(rating);
        repository.save(movie);

        return mapper.fromModelToDto(movie);
    }

}
