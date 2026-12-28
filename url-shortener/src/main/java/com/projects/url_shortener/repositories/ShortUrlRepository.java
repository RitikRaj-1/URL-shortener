package com.projects.url_shortener.repositories;

import com.projects.url_shortener.Entities.ShortUrl;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ShortUrlRepository extends JpaRepository<ShortUrl, Long> {

//  @Query("select su from ShortUrl su left join fetch su.createdBy where su.isPrivate = false order by su.createdAt desc") //the fetch is used to solve the N+1 query problem
  @EntityGraph(attributePaths = {"createdBy"})
  List<ShortUrl> findByIsPrivateFalseOrderByCreatedAtDesc();

  @Query("select su from ShortUrl su left join fetch su.createdBy where su.isPrivate = true")
  List<ShortUrl> findByPrivateTrue();

  boolean existsByShortKey(String shortKey);

  Optional<ShortUrl> findByShortKey(String shortKey);
}
