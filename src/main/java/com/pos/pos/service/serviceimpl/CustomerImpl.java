package com.pos.pos.service.serviceimpl;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.Customer;
import com.pos.pos.dto.CompanyValidationDTO;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.mapper.CustomerMapper;
import com.pos.pos.payload.request.CustomerRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.repository.CompanyRepo;
import com.pos.pos.repository.CustomerRepo;
import com.pos.pos.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CustomerImpl implements CustomerService {
    private final CustomerMapper customerMapper;
    private final CustomerRepo customerRepo;
    private final CompanyRepo companyRepo;

    @Override
    public CustomResponse<Void> createCustomer(String tenantId, CustomerRequest customerRequest) {
        UUID guuid = UUID.fromString(tenantId);
        Company company = companyRepo.findByGuuid(guuid)
                .orElseThrow(() -> new BadRequestException("", "Invalid tenant ID"));
        Customer customer = customerMapper.buildRequestToEntity(customerRequest);
        customer.setCompany(company);
        customerRepo.save(customer);
        return CustomResponse.success("customer added successfully");
    }

}
