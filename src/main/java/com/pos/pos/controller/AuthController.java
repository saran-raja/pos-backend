package com.pos.pos.controller;

import com.pos.pos.dto.AuthResponseDTO;
import com.pos.pos.payload.request.LoginRequest;
import com.pos.pos.payload.request.RegisterRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<CustomResponse<Void>> register(@Valid @RequestBody RegisterRequest request) {
        CustomResponse<Void> response = authService.register(request);
        System.out.println("Register Request: " + request);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<CustomResponse<AuthResponseDTO>> login(@Valid @RequestBody LoginRequest request) {
        CustomResponse<AuthResponseDTO> response = authService.login(request);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}
