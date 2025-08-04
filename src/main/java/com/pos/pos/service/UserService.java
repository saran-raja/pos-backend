package com.pos.pos.service;

import com.pos.pos.dto.UserCreateRequestDTO;
import com.pos.pos.dto.UserResponseDTO;
import com.pos.pos.payload.request.PasswordSetupRequest;

public interface UserService {
    UserResponseDTO createUser(UserCreateRequestDTO req);

    void setPasswordWithToken(PasswordSetupRequest req);

    boolean validateResetToken(String token);
}
