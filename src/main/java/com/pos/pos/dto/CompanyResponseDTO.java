package com.pos.pos.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyResponseDTO {
    private Long id;
    private String companyCode;
    private String companyName;
    private Boolean isRootCompany;
    private Boolean isActive;
    private String email;
}
