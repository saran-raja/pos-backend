package com.pos.pos.repository;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SupplierRepo extends JpaRepository<Supplier, Long> {
    Optional<Supplier> findById(Long id);

    boolean existsByNameAndCompany(String categoryName, Company company);

    // Optional<Supplier> findByCompany_fk();
    List<Supplier> findByCompany(Company company);
}
