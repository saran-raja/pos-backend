package com.pos.pos.repository;

import com.pos.pos.domain.Employee;
import com.pos.pos.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByCompanyIdAndIsRootUserTrue(Long companyId);

    Optional<User> findByGuuid(UUID guuid);

    Optional<User> findByResetToken(String token);


}

