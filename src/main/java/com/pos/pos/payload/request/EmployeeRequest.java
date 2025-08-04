package com.pos.pos.payload.request;

import com.pos.pos.domain.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeRequest {

    private String name;
    private Long roleId;
    private Float salary;
    private String contactInfo;
}
