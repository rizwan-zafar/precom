package com.app.precom.domain.dto.request;

public record UserRequest(String username, String email, String phone, String role, String street, String city, String state, String zipCode) {
}
