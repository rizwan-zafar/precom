package com.app.precom.service.impl;

import java.time.Instant;
import java.util.List;
import com.app.precom.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.precom.domain.dto.response.UserResponse;
import com.app.precom.domain.entity.AddressEntity;
import com.app.precom.domain.entity.UserEntity;
import com.app.precom.domain.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

   @Autowired
   private UserRepository userRepository;

    @Override
    public UserEntity createUser(UserEntity user) {
        UserEntity newUser = UserEntity.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .address(
                    AddressEntity.builder()
                    .city("Karachi")
                    .state("Sindh")
                    .street("ABC")
                    .zipCode("12345")
                    .build()
                )
                .build();
        return userRepository.save(newUser);
    }

    @Override
    public List<UserResponse> getUsers() {
        List<UserEntity> users = userRepository.findAll();
        return users.stream()
                .map(user -> new UserResponse(
                        user.getUsername(),
                        user.getEmail(),
                        user.getPhone(),
                        user.getRole(),
                        user.getAddress()
                ))
                .toList();
    }

}
