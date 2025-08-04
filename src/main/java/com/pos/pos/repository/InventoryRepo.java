package com.pos.pos.repository;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.Inventory;
import com.pos.pos.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InventoryRepo extends JpaRepository<Inventory, Long> {
    Optional<Inventory> findByProduct_Id(Long id);

    List<Inventory> findAllByCompany(Company company);

    boolean existsByProduct(Product product);

    void deleteByProduct(Product product);

    Optional<Inventory> findByProduct(Product product);


}
