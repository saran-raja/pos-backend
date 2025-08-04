package com.pos.pos.service.serviceimpl;

import com.pos.pos.domain.*;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.mapper.InventoryTransactionMapper;
import com.pos.pos.mapper.SaleMapper;
import com.pos.pos.payload.request.SaleItemRequest;
import com.pos.pos.payload.request.SaleRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.repository.*;
import com.pos.pos.service.SaleService;
import com.pos.pos.utility.TransactionType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleImpl implements SaleService {
    private final SaleMapper saleMapper;
    private final SaleRepo saleRepo;
    private final EmployeeRepo employeeRepo;
    private final CustomerRepo customerRepo;
    private final ProductRepo productRepo;
    private final InventoryRepo inventoryRepo;
    private final InventoryTransactionRepo inventoryTransactionRepo;
    private final InventoryTransactionMapper inventoryTransactionMapper;
    private final UserRepository userRepository;

    @Override
    public CustomResponse<Void> createSale(SaleRequest request) {
//        Employee employee = employeeRepo.findById(request.getEmployeeId())
//                .orElseThrow(() -> new BadRequestException("INVALID_EMPLOYEE", "Invalid employee ID"));
        User user = userRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new BadRequestException("INVALID_EMPLOYEE", "Invalid employee ID"));


        Customer customer = null;
        if (request.getCustomerId() != null) {
            customer = customerRepo.findById(request.getCustomerId())
                    .orElseThrow(() -> new BadRequestException("INVALID_CUSTOMER", "Invalid customer ID"));
        }

        List<SaleItem> saleItems = new ArrayList<>();
        float totalAmount = 0f;
        for (SaleItemRequest itemRequest : request.getSaleItems()) {
            Product product = productRepo.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new BadRequestException("INVALID_PRODUCT", "Invalid product ID"));

            Inventory inventory = inventoryRepo.findByProduct_Id(product.getId())
                    .orElseThrow(() -> new BadRequestException("INVENTORY_NOT_FOUND", "Inventory not found"));

            int quantity = itemRequest.getQuantity();
            if (inventory.getQuantityInStock() < quantity) {
                throw new BadRequestException("OUT_OF_STOCK", "Not enough stock for product: " + product.getName());
            }

            float unitPrice = product.getPrice();
            float cgst = unitPrice * 0.09f * quantity;
            float sgst = unitPrice * 0.09f * quantity;

            SaleItem saleItem = saleMapper.buildSaleItem(product, quantity, cgst, sgst, unitPrice);
            saleItems.add(saleItem);
            totalAmount += saleItem.getTotalAmount();

            inventory.setQuantityInStock(inventory.getQuantityInStock() - quantity);
            inventoryRepo.save(inventory);

            InventoryTransaction inventoryTransaction = inventoryTransactionMapper.buildRequestToEntity(quantity, user, product, TransactionType.SALE);
            inventoryTransactionRepo.save(inventoryTransaction);

        }
        Sale sale = saleMapper.buildSaleEntity(user, customer, saleItems, totalAmount);
        saleRepo.save(sale);

        return CustomResponse.success("sale created successfully");
    }
}
