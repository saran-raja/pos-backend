package com.pos.pos.repository;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.Role;
import com.pos.pos.domain.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(String roleName);

    Optional<Role> findById(Long role);

    //    List<Role> findByCompany(String companyId);
    List<Role> findByCompany(Company company);

}
