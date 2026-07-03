package com.virat.snaplink.service.impl;

import com.virat.snaplink.dto.url.CreateShortUrlRequest;
import com.virat.snaplink.dto.url.ShortUrlResponse;
import com.virat.snaplink.dto.url.UpdateShortUrlRequest;
import com.virat.snaplink.dto.url.UrlAnalyticsResponse;
import com.virat.snaplink.mapper.ShortUrlMapper;
import com.virat.snaplink.repository.ShortUrlRepository;
import com.virat.snaplink.service.UrlService;
import com.virat.snaplink.util.SecurityUtils;
import com.virat.snaplink.util.ShortCodeGenerator;
import com.virat.snaplink.util.UrlBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.virat.snaplink.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.virat.snaplink.entity.ShortUrl;
import com.virat.snaplink.exception.ResourceNotFoundException;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UrlServiceImpl implements UrlService {

    private final ShortUrlRepository shortUrlRepository;
    private final ShortUrlMapper shortUrlMapper;
    private final ShortCodeGenerator shortCodeGenerator;
    private final UrlBuilder urlBuilder;

    private ShortUrl getOwnedShortUrl(Long id) {

        User user = SecurityUtils.getCurrentUser();

        ShortUrl shortUrl = shortUrlRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("URL not found."));

        if (!shortUrl.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("URL not found.");
        }

        return shortUrl;
    }



    @Override
    public ShortUrlResponse createShortUrl(CreateShortUrlRequest request) {

        User user = SecurityUtils.getCurrentUser();

        String shortCode = shortCodeGenerator.generateShortCode();
        ShortUrl shortUrl = shortUrlMapper.toEntity(request);

        shortUrl.setShortCode(shortCode);
        shortUrl.setUser(user);
        shortUrl.setClickCount(0L);
        shortUrl.setActive(true);

        ShortUrl savedShortUrl = shortUrlRepository.save(shortUrl);

        ShortUrlResponse response =
                shortUrlMapper.toResponse(savedShortUrl);

        response.setShortUrl(
                urlBuilder.buildShortUrl(savedShortUrl.getShortCode())
        );

        return response;
    }

    @Override
    public String redirect(String shortCode) {

        ShortUrl shortUrl = shortUrlRepository
                .findByShortCodeAndActiveTrue(shortCode)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Short URL not found."));

        shortUrl.setClickCount(shortUrl.getClickCount() + 1);

        shortUrl.setLastAccessedAt(LocalDateTime.now());

        shortUrlRepository.save(shortUrl);

        return shortUrl.getOriginalUrl();
    }

    @Override
    public List<ShortUrlResponse> getMyUrls() {

        User user = SecurityUtils.getCurrentUser();

        List<ShortUrl> urls = shortUrlRepository.findAllByUser(user);

        return urls.stream().map(url -> {

            ShortUrlResponse response = shortUrlMapper.toResponse(url);

            response.setShortUrl(
                    urlBuilder.buildShortUrl(url.getShortCode())
            );

            return response;

        }).toList();
    }

    @Override
    public ShortUrlResponse getUrlById(Long id) {

        User user = SecurityUtils.getCurrentUser();

        ShortUrl shortUrl = getOwnedShortUrl(id);

        ShortUrlResponse response = shortUrlMapper.toResponse(shortUrl);

        response.setShortUrl(
                urlBuilder.buildShortUrl(shortUrl.getShortCode())
        );

        return response;
    }

    @Override
    public ShortUrlResponse updateUrl(
            Long id,
            UpdateShortUrlRequest request
    ) {

        ShortUrl shortUrl = getOwnedShortUrl(id);

        shortUrl.setOriginalUrl(request.getOriginalUrl());
        shortUrl.setTitle(request.getTitle());
        shortUrl.setActive(request.getActive());

        ShortUrl saved = shortUrlRepository.save(shortUrl);

        ShortUrlResponse response = shortUrlMapper.toResponse(saved);

        response.setShortUrl(
                urlBuilder.buildShortUrl(saved.getShortCode())
        );

        return response;
    }

    @Override
    public void deleteUrl(Long id) {

        User user = SecurityUtils.getCurrentUser();

        ShortUrl shortUrl = getOwnedShortUrl(id);

        shortUrlRepository.delete(shortUrl);
    }

    @Override
    public UrlAnalyticsResponse getAnalytics(Long id) {

        ShortUrl shortUrl = getOwnedShortUrl(id);

        return UrlAnalyticsResponse.builder()
                .clickCount(shortUrl.getClickCount())
                .createdAt(shortUrl.getCreatedAt())
                .lastAccessedAt(shortUrl.getLastAccessedAt())
                .active(shortUrl.getActive())
                .build();
    }
}