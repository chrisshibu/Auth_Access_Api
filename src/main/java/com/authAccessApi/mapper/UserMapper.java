package com.authAccessApi.mapper;

import com.authAccessApi.dto.UserRequest;
import com.authAccessApi.dto.UserResponse;
import com.authAccessApi.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    User toEntity(UserRequest request);

    UserResponse toDto(User user);


}
