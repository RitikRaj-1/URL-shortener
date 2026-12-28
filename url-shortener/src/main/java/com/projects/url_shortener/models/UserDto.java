package com.projects.url_shortener.models;

import java.io.Serializable;

public record UserDto(long id, String name, String email) implements Serializable {
}
