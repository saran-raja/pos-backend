package com.pos.pos.controller;

import com.pos.pos.payload.request.CustomerRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Tag(name = "Customer")
@RequestMapping("api/customer")
public class CustomerController {
    private final CustomerService customerService;

    @Operation(summary = "Create new customer")
    @PostMapping("/add-new-Customer/{tenantId}")
    public ResponseEntity<CustomResponse<Void>> CreateCustomer(@PathVariable("tenantId") String tenantId, @RequestBody CustomerRequest customerRequest) {
        CustomResponse<Void> response = customerService.createCustomer(tenantId, customerRequest);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

}
