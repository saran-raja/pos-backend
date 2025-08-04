package com.pos.pos.mapper;

import com.pos.pos.domain.Communication;
import com.pos.pos.domain.Company;
import com.pos.pos.dto.CompanyResponseDTO;
import com.pos.pos.payload.request.CompanyRequest;
import com.pos.pos.utility.RandomIdGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CompanyMapper {
    public static Company toEntity(CompanyRequest request) {
        String companyId = RandomIdGenerator.generateCustomerCode();
        return Company.builder()
                .companyName(request.getCompanyName())
                .companyCode(companyId)
                .isRootCompany(false)
                .isActive(true)
                .build();
    }

    public CompanyResponseDTO toResponse(Company company, Communication communication) {
        return CompanyResponseDTO.builder()
                .id(company.getId())
                .companyCode(company.getCompanyCode())
                .companyName(company.getCompanyName())
                .isRootCompany(company.getIsRootCompany())
                .isActive(company.getIsActive())
                .email(communication != null ? communication.getEmail() : null)
                .build();
    }

}
