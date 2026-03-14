package com.movies.movies.service;

import com.movies.movies.dto.MovieRequestDTO;
import com.movies.movies.dto.MovieResponseDTO;
import com.movies.movies.exception.ResourceNotFoundException;
import com.movies.movies.mapper.GenericMapper;
import com.movies.movies.model.Movie;
import com.movies.movies.repository.MovieRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MovieServiceTest {
    @Mock
    private MovieRepository repository;

    @Mock
    private GenericMapper<MovieRequestDTO, MovieResponseDTO, Movie> mapper;

    @InjectMocks
    private MovieService service;


    @Test
    @DisplayName("Should save a movie successfully when it doesn't exist")
    void save_Success() {
        MovieRequestDTO request = new MovieRequestDTO("Interstellar");
        Movie movie = new Movie();
        movie.setTitle("Interstellar");
        Movie savedMovie = new Movie();
        savedMovie.setId(1L);
        savedMovie.setTitle("Interstellar");
        MovieResponseDTO expectedResponse = new MovieResponseDTO(1L, "Interstellar", false, null);

        when(repository.existsByTitle(anyString())).thenReturn(false);
        when(mapper.fromDtoToModel(any())).thenReturn(movie);
        when(repository.save(any())).thenReturn(savedMovie);
        when(mapper.fromModelToDto(any())).thenReturn(expectedResponse);

        MovieResponseDTO response = service.save(request);

        assertNotNull(response);
        assertEquals("Interstellar", response.title());
        verify(repository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when movie not found by ID")
    void findById_NotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            service.markAsWatched(1L);
        });
    }
}
