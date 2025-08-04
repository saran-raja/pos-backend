package com.pos.pos.repository;

import com.pos.pos.domain.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CompanyRepo extends JpaRepository<Company, Long> {
    boolean existsBycompanyName(String name);

    Optional<Company> findByGuuid(UUID guuid);

    Optional<Company> findByCompanyCode(String companyCode);

}
