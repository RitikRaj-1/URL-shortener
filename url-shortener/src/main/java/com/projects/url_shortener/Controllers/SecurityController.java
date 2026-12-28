package com.projects.url_shortener.Controllers;

import com.projects.url_shortener.Entities.User;
import com.projects.url_shortener.repositories.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityController {

  private final UserRepository userRepository;

  public SecurityController(UserRepository userRepository) {
    this.userRepository = userRepository;
  }


  public User getCurrentUser() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication != null && authentication.isAuthenticated()) {
      return userRepository.findByEmail(authentication.getName()).orElse(null);
    }
    return null;
  }
}
