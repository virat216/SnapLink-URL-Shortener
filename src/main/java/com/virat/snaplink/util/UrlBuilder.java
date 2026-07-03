package com.virat.snaplink.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class UrlBuilder {

    @Value("${app.base-url}")
    private String baseUrl;

    public String buildShortUrl(String shortCode) {

        if (baseUrl.endsWith("/")) {
            return baseUrl + shortCode;
        }

        return baseUrl + "/" + shortCode;
    }
}