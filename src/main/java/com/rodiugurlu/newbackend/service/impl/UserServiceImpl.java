package com.rodiugurlu.newbackend.service.impl;

import com.rodiugurlu.newbackend.dto.UserCreateDto;
import com.rodiugurlu.newbackend.dto.UserDto;
import com.rodiugurlu.newbackend.entity.User;
import com.rodiugurlu.newbackend.mapper.UserMapper;
import com.rodiugurlu.newbackend.repository.UserRepository;
import com.rodiugurlu.newbackend.response.Response;
import com.rodiugurlu.newbackend.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Response<UserDto> create(UserCreateDto dto) {
        User user = userMapper.toEntity(dto);
        User saved = userRepository.save(user);
        return Response.ok(userMapper.toDto(saved));
    }

    @Override
    public Response<UserDto> update(UserDto dto) {
        User user = userRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("User not found with id " + dto.getId()));

        userMapper.updateEntityFromDto(dto, user);
        User updated = userRepository.save(user);

        return Response.ok(userMapper.toDto(updated));
    }

    @Override
    public Response<Void> delete(int id) {
        if (!userRepository.existsById(id)) {
            return Response.error("User not found with id " + id);
        }
        userRepository.deleteById(id);
        return Response.ok(null);
    }

    @Override
    public Response<List<UserDto>> getAll() {
        List<User> users = userRepository.findAll();
        return Response.ok(userMapper.toDtoList(users));
    }
}
