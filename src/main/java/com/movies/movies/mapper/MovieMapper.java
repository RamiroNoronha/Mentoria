package com.movies.movies.mapper;

import com.movies.movies.dto.MovieRequestDTO;
import com.movies.movies.dto.MovieResponseDTO;
import com.movies.movies.model.Movie;
import org.springframework.stereotype.Component;

@Component
public class MovieMapper implements GenericMapper<MovieRequestDTO, MovieResponseDTO, Movie> {
    @Override
    public Movie fromDtoToModel(MovieRequestDTO dto) {
        Movie movie = new Movie();
        movie.setTitle(dto.title());
        return movie;
    }

    @Override
    public MovieResponseDTO fromModelToDto(Movie model) {
        return new MovieResponseDTO(
                model.getId(),
                model.getTitle(),
                model.isWatched(),
                model.getRating()
        );
    }
}
