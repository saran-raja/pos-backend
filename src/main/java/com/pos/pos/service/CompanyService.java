package com.pos.pos.service;

import com.pos.pos.domain.Company;
import com.pos.pos.dto.CompanyResponseDTO;
import com.pos.pos.dto.CompanyValidationDTO;
import com.pos.pos.payload.request.CompanyRequest;
import com.pos.pos.payload.response.CustomResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CompanyService {
    CustomResponse<Company> createCompany(CompanyRequest companyRequest);

    CustomResponse<List<CompanyResponseDTO>> getAllCompanyDetails();

    //    CustomResponse<List> checkCompanyExistsByCompanyId();
    CustomResponse<CompanyValidationDTO> validateCompany(String companyCode);

}
