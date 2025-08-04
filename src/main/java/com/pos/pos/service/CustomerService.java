package com.pos.pos.service;

import com.pos.pos.dto.CompanyValidationDTO;
import com.pos.pos.payload.request.CustomerRequest;
import com.pos.pos.payload.response.CustomResponse;
import org.springframework.stereotype.Service;

@Service
public interface CustomerService {
    CustomResponse<Void> createCustomer(String tenantId, CustomerRequest customerRequest);
//    CustomResponse<CompanyValidationDTO> validateCompany(String companyCode);

}
