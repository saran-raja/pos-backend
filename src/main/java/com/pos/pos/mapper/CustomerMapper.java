package com.pos.pos.mapper;

import com.pos.pos.domain.Customer;
import com.pos.pos.payload.request.CustomerRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerMapper {
    public Customer buildRequestToEntity(CustomerRequest request) {
        return Customer.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .loyaltyPoints(0)
                .build();
    }
}