package com.virat.snaplink.service;

import com.virat.snaplink.dto.url.CreateShortUrlRequest;
import com.virat.snaplink.dto.url.ShortUrlResponse;
import com.virat.snaplink.dto.url.UpdateShortUrlRequest;
import com.virat.snaplink.dto.url.UrlAnalyticsResponse;

import java.util.List;

public interface UrlService {

    ShortUrlResponse createShortUrl(CreateShortUrlRequest request);

    String redirect(String shortCode);

    List<ShortUrlResponse> getMyUrls();

    ShortUrlResponse getUrlById(Long id);

    ShortUrlResponse updateUrl(
            Long id,
            UpdateShortUrlRequest request
    );

    void deleteUrl(Long id);

    UrlAnalyticsResponse getAnalytics(Long id);
}