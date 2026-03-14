package com.movies.movies.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MovieRequestDTO(
        @NotBlank(message = "The title cannot be empty")
        @Size(min = 2, max = 100, message = "The title must be between 2 and 100 characters")
        String title) {
}
