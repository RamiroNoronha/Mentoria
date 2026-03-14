package com.movies.movies.controller;

import com.movies.movies.model.Movie;
import com.movies.movies.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @PostMapping
    public Movie create(@RequestBody Movie movie) {
        return service.save(movie);
    }

    @GetMapping
    public List<Movie> listAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movie> getById(@PathVariable Long id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/watched")
    public Movie markAsWatched(@PathVariable Long id) {
        return service.markAsWatched(id);
    }

    @PatchMapping("/{id}/rate")
    public Movie rate(@PathVariable Long id, @RequestParam int rating) {
        return service.rateMovie(id, rating);
    }

}
