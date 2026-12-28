package com.projects.url_shortener.service.implementation;

import com.projects.url_shortener.Entities.User;
import com.projects.url_shortener.repositories.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SecurityUserDetailsServiceImpl implements UserDetailsService {

  private final UserRepository userRepository;

  public SecurityUserDetailsServiceImpl(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
    return new org.springframework.security.core.userdetails.User(
      user.getEmail(), user.getPassword(), List.of(new SimpleGrantedAuthority(user.getRole().name()))
    );
  }
}
