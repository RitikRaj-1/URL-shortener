package com.projects.url_shortener.models;

import java.io.Serializable;
import java.time.LocalDateTime;

public record ShortUrlDto(long id,
                          String shortKey,
                          String originalKey,
                          UserDto createdBy,
                          Boolean isPrivate,
                          LocalDateTime createdAt,
                          LocalDateTime expiresAt,
                          long clickCount) implements Serializable {
}
