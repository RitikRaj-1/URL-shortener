package com.projects.url_shortener.validators;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

@Component
public class UrlExistenceValidator {
  private static final Logger logger = LoggerFactory.getLogger(UrlExistenceValidator.class);

  public boolean validateUrl(String urlString) {
    try {
      logger.info("Validating url: " + urlString);
      URL url = new URI(urlString).toURL();
      HttpURLConnection connection = (HttpURLConnection) url.openConnection();
      connection.setRequestMethod("HEAD");
      connection.setConnectTimeout(5000);
      connection.setReadTimeout(5000);

      int responseCode = connection.getResponseCode();
      return (responseCode >=200 && responseCode < 400);
    } catch (Exception e) {
      logger.error("Error occurred while validating url: {}", urlString);
      logger.error(e.getMessage());
      return false;
    }
  }
}
