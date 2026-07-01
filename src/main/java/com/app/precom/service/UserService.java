package com.app.precom.service;

import java.util.List;

import com.app.precom.domain.dto.response.UserResponse;
import com.app.precom.domain.entity.UserEntity;

public interface UserService {
UserEntity createUser(UserEntity user);
List<UserResponse> getUsers();

}
