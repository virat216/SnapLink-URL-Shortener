package com.virat.snaplink.dto.url;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UrlAnalyticsResponse {

    private Long clickCount;

    private LocalDateTime createdAt;

    private LocalDateTime lastAccessedAt;

    private Boolean active;

}