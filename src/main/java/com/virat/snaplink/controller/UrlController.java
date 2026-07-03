package com.virat.snaplink.controller;

import com.virat.snaplink.common.ApiResponse;
import com.virat.snaplink.dto.url.CreateShortUrlRequest;
import com.virat.snaplink.dto.url.ShortUrlResponse;
import com.virat.snaplink.dto.url.UpdateShortUrlRequest;
import com.virat.snaplink.dto.url.UrlAnalyticsResponse;
import com.virat.snaplink.service.UrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/urls")
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    @PostMapping
    public ResponseEntity<ApiResponse<ShortUrlResponse>> createShortUrl(
            @Valid @RequestBody CreateShortUrlRequest request
    ) {
        ShortUrlResponse response =
                urlService.createShortUrl(request);

        ApiResponse<ShortUrlResponse> apiResponse =
                ApiResponse.<ShortUrlResponse>builder()
                        .success(true)
                        .message("Short URL created successfully.")
                        .data(response)
                        .build();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(apiResponse);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ShortUrlResponse>>> getMyUrls() {

        List<ShortUrlResponse> response = urlService.getMyUrls();

        return ResponseEntity.ok(
                ApiResponse.<List<ShortUrlResponse>>builder()
                        .success(true)
                        .message("URLs fetched successfully.")
                        .data(response)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ShortUrlResponse>> getUrlById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(

                ApiResponse.<ShortUrlResponse>builder()
                        .success(true)
                        .message("URL fetched successfully.")
                        .data(urlService.getUrlById(id))
                        .build()

        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ShortUrlResponse>> updateUrl(
            @PathVariable Long id,
            @Valid @RequestBody UpdateShortUrlRequest request
    ) {

        return ResponseEntity.ok(

                ApiResponse.<ShortUrlResponse>builder()
                        .success(true)
                        .message("URL updated successfully.")
                        .data(urlService.updateUrl(id, request))
                        .build()

        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteUrl(
            @PathVariable Long id
    ) {

        urlService.deleteUrl(id);

        return ResponseEntity.ok(

                ApiResponse.builder()
                        .success(true)
                        .message("URL deleted successfully.")
                        .data(null)
                        .build()

        );
    }

    @GetMapping("/{id}/analytics")
    public ResponseEntity<ApiResponse<UrlAnalyticsResponse>> getAnalytics(
            @PathVariable Long id
    ) {

        UrlAnalyticsResponse response = urlService.getAnalytics(id);

        ApiResponse<UrlAnalyticsResponse> apiResponse =
                ApiResponse.<UrlAnalyticsResponse>builder()
                        .success(true)
                        .message("Analytics fetched successfully.")
                        .data(response)
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

}