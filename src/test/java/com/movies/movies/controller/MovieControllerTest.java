package com.movies.movies.controller;

import com.movies.movies.dto.MovieRequestDTO;
import com.movies.movies.service.MovieService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MovieController.class)
class MovieControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private MovieService service;

    @Test
    @DisplayName("Should return 400 when title is blank")
    void create_ShouldReturnBadRequest_WhenTitleIsInvalid() throws Exception {
        MovieRequestDTO invalidRequest = new MovieRequestDTO("");

        mockMvc.perform(post("/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Should return 400 when rating is greater than 5")
    void rate_ShouldReturnBadRequest_WhenRatingIsInvalid() throws Exception {
        mockMvc.perform(patch("/movies/1/rate")
                        .param("rating", "10"))
                .andExpect(status().isBadRequest());
    }
}