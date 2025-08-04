package com.pos.pos.repository;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.InventoryTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InventoryTransactionRepo extends JpaRepository<InventoryTransaction, Long> {
    //    List<InventoryTransaction> findAllByTenantId(UUID tenantId);
    List<InventoryTransaction> findByProduct_Company(Company company);

    List<InventoryTransaction> findByCompany(Company company);


}
