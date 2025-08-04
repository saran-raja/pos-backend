package com.pos.pos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyValidationDTO {
//        private Long companyId;
//      private String companyName;
        private String email;
        private Boolean hasRootUser;
        private Boolean isActive;
        private String companyName;
    }


