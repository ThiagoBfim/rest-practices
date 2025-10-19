package com.bomfim.api.service;

import com.bomfim.api.controller.dto.UserResponse;
import com.bomfim.api.domain.UserEntity;
import com.bomfim.api.mapper.UserMapper;
import com.bomfim.api.repository.UserRepository;
import org.jspecify.annotations.Nullable;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper = Mappers.getMapper(UserMapper.class);

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> findAll() {
        List<UserEntity> users = userRepository.findAll();
        return userMapper.toUsers(users);
    }

    public List<UserEntity> findAllEntity() {
        return userRepository.findAll();
    }
}
