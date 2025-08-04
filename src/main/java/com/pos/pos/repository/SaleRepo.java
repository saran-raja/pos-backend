package com.pos.pos.repository;

import com.pos.pos.domain.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepo extends JpaRepository<Sale, Long> {

}
