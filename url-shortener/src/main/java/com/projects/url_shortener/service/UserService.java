package com.projects.url_shortener.service;

import com.projects.url_shortener.models.CreateUserDto;
import com.projects.url_shortener.models.UserDto;

public interface UserService {
  CreateUserDto createUser(CreateUserDto userDto);
}
