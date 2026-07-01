package com.app.precom.domain.controller;
import org.springframework.web.bind.annotation.RestController;

import com.app.precom.domain.dto.response.UserResponse;
import com.app.precom.domain.entity.UserEntity;
import com.app.precom.service.UserService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/api/users")
    public List<UserResponse> getUser() {
        return userService.getUsers();
    }

    @PostMapping("/api/users")
    public UserEntity createUser(@RequestBody UserEntity user) {
        return userService.createUser(user);
    }



}
