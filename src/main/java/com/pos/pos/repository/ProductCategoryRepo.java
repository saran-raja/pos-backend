package com.pos.pos.repository;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductCategoryRepo extends JpaRepository<ProductCategory, Long> {
    @Override
    Optional<ProductCategory> findById(Long id);

    boolean existsByCategoryNameAndCompany(String categoryName, Company company);

    Optional<ProductCategory> findByGuuid(UUID categoryGuuid);

    boolean existsByCategoryName(String category);

    List<ProductCategory> findByCompany(Company company);

    Optional<ProductCategory> findByCategoryName(String categoryName);

}
