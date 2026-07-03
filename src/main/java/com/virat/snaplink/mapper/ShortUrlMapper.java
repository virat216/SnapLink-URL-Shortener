package com.virat.snaplink.mapper;

import com.virat.snaplink.dto.url.CreateShortUrlRequest;
import com.virat.snaplink.dto.url.ShortUrlResponse;
import com.virat.snaplink.entity.ShortUrl;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ShortUrlMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "shortCode", ignore = true)
    @Mapping(target = "clickCount", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "expiresAt", ignore = true)
    @Mapping(target = "lastAccessedAt", ignore = true)
    @Mapping(target = "user", ignore = true)
    ShortUrl toEntity(CreateShortUrlRequest request);

    @Mapping(target = "shortUrl", ignore = true)
    ShortUrlResponse toResponse(ShortUrl shortUrl);
}