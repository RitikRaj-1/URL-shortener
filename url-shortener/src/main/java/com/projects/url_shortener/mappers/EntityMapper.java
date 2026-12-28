package com.projects.url_shortener.mappers;

import com.projects.url_shortener.Entities.ShortUrl;
import com.projects.url_shortener.Entities.User;
import com.projects.url_shortener.models.CreateUserDto;
import com.projects.url_shortener.models.ShortUrlDto;
import com.projects.url_shortener.models.UserDto;
import org.springframework.stereotype.Component;

@Component
public class EntityMapper {

  public UserDto toUserDto(User user) {
        return new UserDto(user.getId(), user.getName(), user.getEmail());
  }

  public ShortUrlDto toShortUrlDto(ShortUrl shortUrl) {
    UserDto userDto = null;
    if (shortUrl.getCreatedBy() != null && shortUrl.getCreatedBy().getId() != null) {
      userDto = toUserDto(shortUrl.getCreatedBy());
    }
    return new ShortUrlDto(
      shortUrl.getId(),
      shortUrl.getShortKey(),
      shortUrl.getOriginalKey(),
      userDto,
      shortUrl.getIsPrivate(),
      shortUrl.getCreatedAt(),
      shortUrl.getExpiresAt(),
      shortUrl.getClickCount()
    );
  }

  public User userDtoToEntity(CreateUserDto userDto) {
    return new User(
      userDto.getPassword(),
      userDto.getName(),
      userDto.getRole(),
      userDto.getEmail()
    );
  }
}
