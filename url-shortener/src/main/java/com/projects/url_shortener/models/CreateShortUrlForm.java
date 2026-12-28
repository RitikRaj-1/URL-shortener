package com.projects.url_shortener.models;

import jakarta.validation.constraints.NotBlank;

public record CreateShortUrlForm(@NotBlank(message = "Original url is Required") String originalUrl) {
}
