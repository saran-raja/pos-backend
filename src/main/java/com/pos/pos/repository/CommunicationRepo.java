package com.pos.pos.repository;

import com.pos.pos.domain.Communication;
import com.pos.pos.domain.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CommunicationRepo extends JpaRepository<Communication, Long> {
    Communication findByCompany(Company company);

    //    Communication findByCompanyId(Long companyId);
    Optional<Communication> findByCompanyId(Long companyId);
//    Optional<Communication> findByCompanyEmail(String email);


}
