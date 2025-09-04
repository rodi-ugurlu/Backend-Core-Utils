package com.rodiugurlu.newbackend.controller;

import com.rodiugurlu.newbackend.dto.UserCreateDto;
import com.rodiugurlu.newbackend.dto.UserDto;
import com.rodiugurlu.newbackend.entity.User;
import com.rodiugurlu.newbackend.response.Response;
import com.rodiugurlu.newbackend.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController implements CrudController<User, UserDto> {

    private final IUserService userService;

    @Override
    public Response<java.util.List<UserDto>> getAll() {
        return userService.getAll();
    }

    @Override
    public Response<UserDto> update(@RequestBody UserDto dto) {
        return userService.update(dto);
    }

    @DeleteMapping("/delete/{id}")
    @Override
    public Response<Void> delete(@PathVariable("id") int id) {
        return userService.delete(id);
    }

}
