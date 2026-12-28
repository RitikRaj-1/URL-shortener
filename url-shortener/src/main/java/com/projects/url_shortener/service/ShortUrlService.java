package com.projects.url_shortener.service;

import com.projects.url_shortener.Entities.ShortUrl;
import com.projects.url_shortener.models.CreateShortUrlCmd;
import com.projects.url_shortener.models.ShortUrlDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ShortUrlService {

  List<ShortUrlDto> findPrivateUrls();

  List<ShortUrlDto> findPublicUrls();

  ShortUrlDto createShortUrl(CreateShortUrlCmd createShortUrlCmd);

  ShortUrlDto retrieveUrl(String shortKey);
}
