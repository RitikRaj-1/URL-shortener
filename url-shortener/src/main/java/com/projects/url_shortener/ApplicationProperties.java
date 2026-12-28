package com.projects.url_shortener;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "app")
@Validated
public record ApplicationProperties(
      @NotBlank
      @DefaultValue("http://localhost:8081")
      String baseUrl,
      @NotNull
      @Min(1)
      @Max(365)
      int defaultDays,
      @DefaultValue("false")
      Boolean validateOriginalUrl
) {
}
