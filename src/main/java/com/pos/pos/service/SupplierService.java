package com.pos.pos.service;

import com.pos.pos.domain.Supplier;
import com.pos.pos.dto.SupplierDTO;
import com.pos.pos.payload.request.NewSupplierRequest;
import com.pos.pos.payload.response.CustomResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public interface SupplierService {
    CustomResponse<Void> createSupplier(String tenantId, NewSupplierRequest newSuplierRequest);

    CustomResponse<List<SupplierDTO>> findSupplierByCompany(String tenantId);
}
