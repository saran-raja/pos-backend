package com.pos.pos.mapper;

import com.pos.pos.domain.Role;
import com.pos.pos.dto.RoleResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {
    public RoleResponseDTO toResponse(Role role) {
        return RoleResponseDTO.builder()
                .id(role.getId().longValue())
                .roleName(role.getRoleName())
                .description(role.getDescription())
                .companyId(role.getCompany().getGuuid().toString())
                .companyName(role.getCompany().getCompanyName())
                .build();
    }
}
