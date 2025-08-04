package com.pos.pos.service.serviceimpl;

import com.pos.pos.config.CustomUserDetails;
import com.pos.pos.config.JwtService;
import com.pos.pos.domain.Communication;
import com.pos.pos.domain.Company;
import com.pos.pos.domain.Role;
import com.pos.pos.domain.User;
import com.pos.pos.dto.AuthResponseDTO;
import com.pos.pos.dto.UserResponseDTO;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.mapper.UserMapper;
import com.pos.pos.payload.request.LoginRequest;
import com.pos.pos.payload.request.RegisterRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.repository.CommunicationRepo;
import com.pos.pos.repository.CompanyRepo;
import com.pos.pos.repository.RoleRepository;
import com.pos.pos.repository.UserRepository;
import com.pos.pos.service.AuthService;
import com.pos.pos.utility.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtService jwtService;
    private final CompanyRepo companyRepo;
    private final EmailService emailService;
    private final CommunicationRepo communicationRepo;


    @Override
    public CustomResponse<Void> register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already in use", "Email already in use");
        }
        Company company = companyRepo.findByCompanyCode(request.getCompanyCode())
                .orElseThrow(() -> new BadRequestException("", "Invalid tenant ID"));
        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new BadRequestException("Role not found", "Role not found"));

        User user = User.builder()
                .username(request.getUsername())
                .company(company)
                .email(request.getEmail())
                .isRootUser(true)
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .enabled(true)
                .build();
        userRepository.save(user);
        emailService.sendWelcomeEmail(
                user.getEmail(),
                company.getCompanyName(),
                company.getCompanyCode()
        );
        return CustomResponse.success("user registered successfully");
    }

    @Override
    public CustomResponse<AuthResponseDTO> login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("INVALID_CREDENTIALS", "Invalid email or password"));
//     Communication communication =  communicationRepo.findByCompanyEmail(request.getEmail())
//                .orElseThrow(() -> new BadRequestException("INVALID_EMAIL", "Invalid email"));


        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadRequestException("INVALID_CREDENTIALS", "Invalid email or password");
        }

        if (!user.getEnabled()) {
            throw new BadRequestException("USER_DISABLED", "User account is disabled");
        }

        CustomUserDetails userDetails = new CustomUserDetails(user);
        String token = jwtService.generateToken(userDetails, user.getUsername(), user.getRole().getRoleName(), user.getCompany().getGuuid(), user.getGuuid(), user.getCompany().getCompanyName());
        UserResponseDTO userDto = userMapper.toResponse(user);
        AuthResponseDTO authResponse = new AuthResponseDTO(token, userDto);

        return CustomResponse.success("Logged in successfully", authResponse);
    }


}
