package com.pos.pos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserCreateRequestDTO {
    private String username;
    private String email;
    private Long companyId;
    private Long roleId;
    private String contactInfo;
    private String department;
    private String designation;
    private Double salary;

}
