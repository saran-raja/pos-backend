package com.pos.pos.service.serviceimpl;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.Supplier;
import com.pos.pos.dto.SupplierDTO;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.mapper.SupplierMapper;
import com.pos.pos.payload.request.NewSupplierRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.repository.CompanyRepo;
import com.pos.pos.repository.SupplierRepo;
import com.pos.pos.service.SupplierService;
import com.pos.pos.validation.SupplierValidation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class SupplierImpl implements SupplierService {
    private final SupplierRepo supplierRepo;
    private final SupplierMapper supplierMapper;
    private final SupplierValidation supplierValidation;
    private final CompanyRepo companyRepo;

    @Override
    public CustomResponse<Void> createSupplier(String tenantId, NewSupplierRequest newSuplierRequest) {
        UUID guuid = UUID.fromString(tenantId);
        Company company = companyRepo.findByGuuid(guuid)
                .orElseThrow(() -> new BadRequestException("", "Invalid tenant ID"));

        boolean exists = supplierRepo.existsByNameAndCompany(newSuplierRequest.getName(), company);
        if (exists) {
            throw new BadRequestException("Supplier already Exists", "Supplier already Exists");
        }

        supplierValidation.validateSupplier(newSuplierRequest);
        Supplier supplier = supplierMapper.buildRequestToEntity(newSuplierRequest);
        supplier.setCompany(company);
        Supplier CreateSupplier = supplierRepo.save(supplier);
        return CustomResponse.success("Supplier Created Successfully");
    }

    @Override
    public CustomResponse<List<SupplierDTO>> findSupplierByCompany(String tenantId) {
        UUID guuid = UUID.fromString(tenantId);
        Company company = companyRepo.findByGuuid(guuid)
                .orElseThrow(() -> new BadRequestException("", "Invalid tenant ID"));
        List<Supplier> suppliers = supplierRepo.findByCompany(company);
        List<SupplierDTO> supplier = supplierMapper.toDto(suppliers);
        return CustomResponse.success("Suppliers fetched successfully", supplier);
    }
}
