package com.projects.url_shortener;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordUtility {

  public static void main(String[] args) {
    PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    System.out.println(passwordEncoder.encode("password456"));
    System.out.println(passwordEncoder.encode("admin123"));
    System.out.println(passwordEncoder.encode("priya123"));
    System.out.println(passwordEncoder.encode("amit123"));
  }
}
