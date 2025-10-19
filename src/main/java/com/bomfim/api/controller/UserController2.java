package com.bomfim.api.controller;

import com.bomfim.api.controller.dto.UserRequest;
import com.bomfim.api.controller.dto.UserResponse;
import com.bomfim.api.service.UserService;
import org.apache.commons.lang3.NotImplementedException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController2 implements UsersApi {

    private final UserService userService;

    public UserController2(UserService userService) {
        this.userService = userService;
    }

    @Override
    public ResponseEntity<UserResponse> createUser(UserRequest userRequest) {
        System.out.println(userRequest);
        throw new NotImplementedException();
    }

    @Override
    public ResponseEntity<List<UserResponse>> findAllUsers(String name) {
        return ResponseEntity.ok(userService.findAll());
    }
}
