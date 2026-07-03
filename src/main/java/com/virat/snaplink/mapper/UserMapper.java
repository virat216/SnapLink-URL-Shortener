package com.virat.snaplink.mapper;

import com.virat.snaplink.dto.auth.RegisterRequest;
import com.virat.snaplink.dto.auth.UserResponse;
import com.virat.snaplink.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "shortUrls", ignore = true)
    User toEntity(RegisterRequest registerRequest);

    UserResponse toUserResponse(User user);
}