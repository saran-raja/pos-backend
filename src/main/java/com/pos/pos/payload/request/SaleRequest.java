package com.pos.pos.payload.request;

import com.pos.pos.domain.Customer;
import com.pos.pos.domain.Employee;
import com.pos.pos.domain.SaleItem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleRequest {
    private Long customerId;
    private Long employeeId;
    //    private Float totalAmount;
//    private LocalDateTime saleDate;
//    private List<SaleItem> saleItems = new ArrayList<>();
    private List<SaleItemRequest> saleItems;

}
