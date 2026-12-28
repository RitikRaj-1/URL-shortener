package com.projects.url_shortener.service.implementation;

import com.projects.url_shortener.Entities.User;
import com.projects.url_shortener.mappers.EntityMapper;
import com.projects.url_shortener.models.CreateUserDto;
import com.projects.url_shortener.models.UserDto;
import com.projects.url_shortener.repositories.UserRepository;
import com.projects.url_shortener.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UserServiceImpl implements UserService {

  @Autowired
  UserRepository userRepository;

  @Autowired
  EntityMapper entityMapper;

  @Autowired
  PasswordEncoder passwordEncoder;

  @Override
  public CreateUserDto createUser(CreateUserDto userDto) {
    User user = entityMapper.userDtoToEntity(userDto);
    user.setPassword(passwordEncoder.encode(userDto.getPassword()));
    userRepository.save(user);
    return userDto;
  }
}
