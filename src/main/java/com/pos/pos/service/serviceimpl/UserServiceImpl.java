package com.pos.pos.service.serviceimpl;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.EmployeeProfile;
import com.pos.pos.domain.Role;
import com.pos.pos.domain.User;
import com.pos.pos.dto.UserCreateRequestDTO;
import com.pos.pos.dto.UserResponseDTO;
import com.pos.pos.mapper.UserMapper;
import com.pos.pos.payload.request.PasswordSetupRequest;
import com.pos.pos.repository.CompanyRepo;
import com.pos.pos.repository.EmployeeProfileRepository;
import com.pos.pos.repository.RoleRepository;
import com.pos.pos.repository.UserRepository;
import com.pos.pos.service.MailService;
import com.pos.pos.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final CompanyRepo companyRepo;
    private final RoleRepository roleRepo;
    private final EmployeeProfileRepository employeeProfileRepo;
    private final UserMapper userMapper;
    private final PasswordEncoder encoder;
    private final MailService mailService;

    private static final Duration TOKEN_LIFE = Duration.ofHours(24);

    @Override
    public UserResponseDTO createUser(UserCreateRequestDTO req) {
        if (userRepo.existsByEmail(req.getEmail()))
            throw new IllegalArgumentException("Email already in use");

        Company company = companyRepo.findById(req.getCompanyId())
                .orElseThrow(() -> new IllegalArgumentException("Company not found"));
        Role role = roleRepo.findById(req.getRoleId())
                .orElseThrow(() -> new IllegalArgumentException("Role not found"));

        User user = userMapper.toEntity(req, company, role);
        user.setPassword(encoder.encode(UUID.randomUUID().toString()));
        user.setResetToken(UUID.randomUUID().toString());
        user.setResetTokenExpiry(Instant.now().plus(TOKEN_LIFE));

        User savedUser = userRepo.save(user);

        EmployeeProfile profile = userMapper.toEmployeeProfile(req, savedUser);
        employeeProfileRepo.save(profile);

        String link = String.format("http://localhost:3000//setup-password?token=%s", user.getResetToken());
        mailService.sendInvite(savedUser.getEmail(), link, company.getCompanyName());

        return userMapper.toDto(savedUser);
    }

    @Override
    public boolean validateResetToken(String token) {
        return userRepo.findByResetToken(token)
                .filter(u -> u.getResetTokenExpiry().isAfter(Instant.now()))
                .isPresent();
    }

    @Override
    public void setPasswordWithToken(PasswordSetupRequest req) {
        User user = userRepo.findByResetToken(req.getToken())
                .orElseThrow(() -> new IllegalArgumentException("Invalid token"));

        if (user.getResetTokenExpiry().isBefore(Instant.now()))
            throw new IllegalStateException("Token expired");

        user.setPassword(encoder.encode(req.getNewPassword()));
        user.setResetToken(null);
        user.setResetTokenExpiry(null);
        userRepo.save(user);
    }
}
