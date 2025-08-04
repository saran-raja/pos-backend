package com.pos.pos.service;

import com.pos.pos.dto.AuthResponseDTO;
import com.pos.pos.payload.request.LoginRequest;
import com.pos.pos.payload.request.RegisterRequest;
import com.pos.pos.payload.response.CustomResponse;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {
    CustomResponse<Void> register(RegisterRequest request);

    CustomResponse<AuthResponseDTO> login(LoginRequest request);
}
