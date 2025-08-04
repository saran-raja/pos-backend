package com.pos.pos.repository;

import com.pos.pos.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
    @Override
    Optional<Customer> findById(Long id);
}
