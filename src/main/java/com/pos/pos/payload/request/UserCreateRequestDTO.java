package com.pos.pos.payload.request;


import lombok.Data;


@Data
public class UserCreateRequestDTO {
    private String username;
    private String email;
    private Long companyId;
    private Long roleId;
    private String contactInfo;
    private String designation;
    private Double salary;
    private String department;
}

