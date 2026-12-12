package com.tanietravel.tanie_travel_backend.mapper;

import com.tanietravel.tanie_travel_backend.dto.UserResponse;
import com.tanietravel.tanie_travel_backend.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "role", source = "role.name")
    UserResponse toResponse(User user);

}