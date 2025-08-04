package com.pos.pos.payload.request.Inventory;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class InventoryRequest {


     private Long product;

     private Integer quantityInStock;

    private LocalDateTime lastRestocked;

//    private Company company;

}
