package com.pos.pos.mapper;

import com.pos.pos.domain.*;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.payload.request.SaleItemRequest;
import com.pos.pos.payload.request.SaleRequest;
import com.pos.pos.repository.CustomerRepo;
import com.pos.pos.repository.EmployeeRepo;
import com.pos.pos.repository.InventoryRepo;
import com.pos.pos.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SaleMapper {
    private final EmployeeRepo employeeRepo;
    private final CustomerRepo customerRepo;
    private final ProductRepo productRepo;
    private final InventoryRepo inventoryRepo;


    public Sale buildSaleEntity(User user, Customer customer, List<SaleItem> saleItems, float totalAmount) {
        Sale sale = Sale.builder()
                .user(user)
                .customer(customer)
                .saleDate(LocalDateTime.now())
                .totalAmount(totalAmount)
                .saleItems(saleItems)
                .build();

        for (SaleItem item : saleItems) {
            item.setSale(sale);
        }

        return sale;
    }

    public SaleItem buildSaleItem(Product product, int quantity, float cgst, float sgst, float unitPrice) {
        float total = (unitPrice * quantity) + cgst + sgst;

        return SaleItem.builder()
                .product(product)
                .quantity(quantity)
                .unitPrice(unitPrice)
                .cgstAmount(cgst)
                .sgstAmount(sgst)
                .totalAmount(total)
                .build();
    }
}
//    public Sale buildRequestToEntity(SaleRequest request) {
//        Employee employee = employeeRepo.findById(request.getEmployeeId())
//                .orElseThrow(() -> new BadRequestException("INVALID_EMPLOYEE", "Invalid employee ID"));
//
//        Customer customer = null;
//        if (request.getCustomerId() != null) {
//            customer = customerRepo.findById(request.getCustomerId())
//                    .orElseThrow(() -> new BadRequestException("INVALID_CUSTOMER", "Invalid customer ID"));
//        }
//        List<SaleItem> saleItems = new ArrayList<>();
//        float totalAmount = 0f;
//        for (SaleItemRequest saleItemRequest : request.getSaleItems()) {
//            Product product = productRepo.findById(saleItemRequest.getProductId())
//                    .orElseThrow(() -> new BadRequestException("", ""));
//           Inventory inventory= inventoryRepo.findByProduct_ProductId(product.getProductId())
//                   .orElseThrow(()->new BadRequestException("","unable to fetch inventory details"));
//            if (inventory.getQuantityInStock() <= 0) {
//                throw new BadRequestException("OUT_OF_STOCK", "Not enough stock for product: " + product.getName());
//            }
//
//
//            float unitPrice = product.getPrice();
//            int quantity = saleItemRequest.getQuantity();
//            float cgst = unitPrice * 0.09f * quantity;
//            float sgst = unitPrice * 0.09f * quantity;
//            float itemTotal = (unitPrice * quantity) + cgst + sgst;
//
//            SaleItem saleItem = SaleItem.builder()
//                    .product(product)
//                    .quantity(quantity)
//                    .unitPrice(unitPrice)
//                    .cgstAmount(cgst)
//                    .sgstAmount(sgst)
//                    .totalAmount(totalAmount)
//                    .build();
//            saleItems.add(saleItem);
//            totalAmount += itemTotal;
//        }
//
//        Sale sale = Sale.builder()
//                .employee(employee)
//                .customer(customer)
//                .saleDate(LocalDateTime.now())
//                .totalAmount(totalAmount)
//                .saleItems(saleItems)
//                .build();
//
//            for (SaleItem item : saleItems) {
//            item.setSale(sale);
//             }
//     return sale;
//    }}