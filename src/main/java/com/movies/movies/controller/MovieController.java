package com.movies.movies.controller;

import com.movies.movies.dto.MovieRequestDTO;
import com.movies.movies.dto.MovieResponseDTO;
import com.movies.movies.model.Movie;
import com.movies.movies.service.MovieService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@Validated
public class MovieController {
    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @PostMapping
    public MovieResponseDTO create(@Valid @RequestBody MovieRequestDTO dto) {
        return service.save(dto);
    }

    @GetMapping
    public List<MovieResponseDTO> listAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponseDTO> getById(@PathVariable Long id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/watched")
    public MovieResponseDTO markAsWatched(@PathVariable Long id) {
        return service.markAsWatched(id);
    }

    @PatchMapping("/{id}/rate")
    public MovieResponseDTO rate(@PathVariable Long id, @Min(value = 1, message = "The minimum rating is 1")
    @Max(value = 5, message = "The maximum rating is 5") @RequestParam int rating) {
        return service.rateMovie(id, rating);
    }

}
