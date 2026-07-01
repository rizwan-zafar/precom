package com.app.precom.domain.dto.response;

import com.app.precom.domain.entity.AddressEntity;
import com.app.precom.domain.enums.UserRole;

public record UserResponse(
    String username, String email, String phone, UserRole role, AddressEntity address
) {
}
