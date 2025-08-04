package com.pos.pos.controller;

import com.pos.pos.dto.UserCreateRequestDTO;
import com.pos.pos.dto.UserResponseDTO;
import com.pos.pos.payload.request.PasswordSetupRequest;
import com.pos.pos.service.UserDetailsService;
import com.pos.pos.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userDetailsService;

    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@RequestBody @Valid UserCreateRequestDTO req) {
        return ResponseEntity.ok(userDetailsService.createUser(req));
    }

    @GetMapping("/validate-token")
    public ResponseEntity<Void> validate(@RequestParam String token) {
        return userDetailsService.validateResetToken(token)
                ? ResponseEntity.ok().build()
                : ResponseEntity.status(HttpStatus.GONE).build();
    }

    @PostMapping("/setup-password")
    public ResponseEntity<Void> setup(@RequestBody @Valid PasswordSetupRequest req) {
        userDetailsService.setPasswordWithToken(req);
        return ResponseEntity.ok().build();
    }

}
