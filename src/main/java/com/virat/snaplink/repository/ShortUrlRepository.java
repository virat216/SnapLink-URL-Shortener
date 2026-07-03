package com.virat.snaplink.repository;

import com.virat.snaplink.entity.ShortUrl;
import com.virat.snaplink.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ShortUrlRepository extends JpaRepository<ShortUrl, Long> {

    Optional<ShortUrl> findByShortCode(String shortCode);

    Optional<ShortUrl> findByShortCodeAndActiveTrue(String shortCode);

    boolean existsByShortCode(String shortCode);

    List<ShortUrl> findAllByUser(User user);
}