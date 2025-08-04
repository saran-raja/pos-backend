package com.pos.pos.mapper;

import com.pos.pos.domain.Supplier;
import com.pos.pos.dto.SupplierDTO;
import com.pos.pos.payload.request.NewSupplierRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SupplierMapper {

    public Supplier buildRequestToEntity(NewSupplierRequest request) {
        return Supplier.builder()
                .name(request.getName())
                .contactName(request.getContactName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .address(request.getAddress())
                .build();
    }

    public List<SupplierDTO> toDto(List<Supplier> suppliers) {
        return suppliers.stream()
                .map(supplier -> SupplierDTO.builder()
                        .supplierId(supplier.getId())
                        .guuid(supplier.getGuuid())
                        .name(supplier.getName())
                        .companyId(supplier.getCompany().getId())
                        .email(supplier.getEmail())
                        .contactName(supplier.getContactName())
                        .phone(supplier.getPhone())
                        .address(supplier.getAddress())
                        .build()
                )
                .collect(Collectors.toList());
    }

}
