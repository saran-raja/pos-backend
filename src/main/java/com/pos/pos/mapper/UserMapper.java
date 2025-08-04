package com.pos.pos.mapper;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.EmployeeProfile;
import com.pos.pos.domain.Role;
import com.pos.pos.domain.User;
import com.pos.pos.dto.UserCreateRequestDTO;
import com.pos.pos.dto.UserResponse;
import com.pos.pos.dto.UserResponseDTO;
import com.pos.pos.utility.RandomIdGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserMapper {
    public static UserResponseDTO toResponse(User user) {

        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .tenantId(UUID.randomUUID())
                .companyId(RandomIdGenerator.generateCustomerCode())
                .email(user.getEmail())
                .role(user.getRole().getRoleName())
                .build();
    }

    public User toEntity(UserCreateRequestDTO dto, Company company, Role role) {
        return User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .company(company)
                .role(role)
                .enabled(true)
                .isRootUser(false)
                .build();
    }

    public EmployeeProfile toEmployeeProfile(UserCreateRequestDTO dto, User user) {
        return EmployeeProfile.builder()
                .user(user)
                .contactInfo(dto.getContactInfo())
                .designation(dto.getDesignation())
                .salary(dto.getSalary().floatValue())
                .department(dto.getDepartment())
                .build();
    }

    public UserResponseDTO toDto(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().getRoleName())
                .companyId(user.getCompany().getCompanyName())
                .build();
    }

}