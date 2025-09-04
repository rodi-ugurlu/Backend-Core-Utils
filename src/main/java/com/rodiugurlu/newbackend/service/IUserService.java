package com.rodiugurlu.newbackend.service;

import com.rodiugurlu.newbackend.dto.UserCreateDto;
import com.rodiugurlu.newbackend.dto.UserDto;
import com.rodiugurlu.newbackend.response.Response;

public interface IUserService {
    Response<UserDto> create(UserCreateDto dto);
    Response<UserDto> update(UserDto dto);
    Response<Void> delete(int id);
    Response<java.util.List<UserDto>> getAll();
}
