package com.projects.url_shortener.service.implementation;

import com.projects.url_shortener.ApplicationProperties;
import com.projects.url_shortener.Entities.ShortUrl;
import com.projects.url_shortener.mappers.EntityMapper;
import com.projects.url_shortener.models.CreateShortUrlCmd;
import com.projects.url_shortener.models.ShortUrlDto;
import com.projects.url_shortener.repositories.ShortUrlRepository;
import com.projects.url_shortener.service.ShortUrlService;
import com.projects.url_shortener.validators.UrlExistenceValidator;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class ShortUrlServiceImpl implements ShortUrlService {

  private final ApplicationProperties applicationProperties;

  private final int MIN_EXPIRY;

  private final ShortUrlRepository shortUrlRepository;
  private final EntityMapper entityMapper;
  private final UrlExistenceValidator urlExistenceValidator;

  private static final String CHARACTERS =
    "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
  private static final int SHORT_KEY_LENGTH = 6;
  private static final SecureRandom RANDOM = new SecureRandom();

  public ShortUrlServiceImpl(ApplicationProperties applicationProperties, ShortUrlRepository shortUrlRepository, EntityMapper entityMapper, UrlExistenceValidator urlExistenceValidator) {
    this.applicationProperties = applicationProperties;
    this.shortUrlRepository = shortUrlRepository;
    this.entityMapper = entityMapper;
    this.MIN_EXPIRY = applicationProperties.defaultDays();
    this.urlExistenceValidator = urlExistenceValidator;
  }


  @Override
  public List<ShortUrlDto> findPrivateUrls() {
    List<ShortUrl> shortUrls = shortUrlRepository.findByPrivateTrue();
    return mapToDto(shortUrls);
  }

  @Override
  public List<ShortUrlDto> findPublicUrls() {
    List<ShortUrl> shortUrls = shortUrlRepository.findByIsPrivateFalseOrderByCreatedAtDesc();
    return mapToDto(shortUrls);
  }

  private List<ShortUrlDto> mapToDto(List<ShortUrl> shortUrls) {
    List<ShortUrlDto> dtos = new ArrayList<>();
    for (ShortUrl shortUrl : shortUrls) {
      dtos.add(entityMapper.toShortUrlDto(shortUrl));
    }
    return dtos;
  }

  @Override
  @Transactional
  public ShortUrlDto createShortUrl(CreateShortUrlCmd createShortUrlCmd) {
    if(applicationProperties.validateOriginalUrl()) {
      boolean isValid = urlExistenceValidator.validateUrl(createShortUrlCmd.originalUrl());
      if (!isValid) {
        throw new IllegalArgumentException("Invalid url provided: " + createShortUrlCmd.originalUrl());
      }
    }
    var shortKey = generateUniqueShortKey();
    var shortUrl = new ShortUrl();
    shortUrl.setShortKey(shortKey);
    shortUrl.setOriginalKey(createShortUrlCmd.originalUrl());
    shortUrl.setExpiresAt(LocalDateTime.now().plusDays(MIN_EXPIRY));
    shortUrl.setIsPrivate(Boolean.FALSE);
    shortUrl.setCreatedBy(null);
    shortUrl.setCreatedAt(LocalDateTime.now());
    shortUrl.setClickCount(0L);
    shortUrlRepository.save(shortUrl);
    return entityMapper.toShortUrlDto(shortUrl);
  }

  @Override
  @Transactional
  public ShortUrlDto retrieveUrl(String shortKey) {
    Optional<ShortUrl> shortUrl = shortUrlRepository.findByShortKey(shortKey);
    if (shortUrl.get().getExpiresAt() != null && shortUrl.get().getExpiresAt().isBefore(LocalDateTime.now())) {
      throw new RuntimeException("The url is expired: " + shortKey);
    }
    shortUrl.get().setClickCount(shortUrl.get().getClickCount() + 1);
    shortUrlRepository.save(shortUrl.get());
    return entityMapper.toShortUrlDto(shortUrl.orElse(null));
  }

  private static String generateRandomString() {
    StringBuilder sb = new StringBuilder();
    for (int i=0; i<SHORT_KEY_LENGTH; i++) {
      sb.append(CHARACTERS.charAt(RANDOM.nextInt(CHARACTERS.length())));
    }
    return sb.toString();
  }

  private String generateUniqueShortKey() {
    String shortKey;
    do {
      shortKey = generateRandomString();
    } while (
      shortUrlRepository.existsByShortKey(shortKey)
    );
    return shortKey;
  }


}
