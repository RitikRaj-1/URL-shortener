package com.projects.url_shortener.models;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class CreateUserDto {

  private String name;
  private String email;
  private String password;
  private Role role;

  public CreateUserDto() {
  }

  public CreateUserDto(String name, String email, String password, Role role) {
    this.name = name;
    this.email = email;
    this.password = password;
    this.role = role;
  }
}
