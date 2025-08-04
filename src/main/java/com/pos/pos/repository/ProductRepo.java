package com.pos.pos.repository;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepo extends JpaRepository<Product, Long> {

    Product findByGuuid(UUID guuid);

    List<Product> findByCompany_Guuid(UUID guuid);

    List<Product> findByCompany_GuuidAndIsActive(UUID companyGuuid, boolean isActive);

    boolean existsByNameAndCompany(String categoryName, Company company);

    //    Optional<Product> findByGuuidAndCompany_TenantId(UUID guuid, String tenantId);
    Optional<Product> findByGuuidAndCompany_Guuid(UUID productGuuid, UUID companyGuuid);


}
