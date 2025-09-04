package com.rodiugurlu.newbackend.mapper;

import com.rodiugurlu.newbackend.dto.UserCreateDto;
import com.rodiugurlu.newbackend.dto.UserDto;
import com.rodiugurlu.newbackend.entity.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserCreateDto userDto);

    UserDto toDto(User saved);

    UserDto updateEntityFromDto(UserDto dto, User user);

    List<UserDto> toDtoList(List<User> users);
}
