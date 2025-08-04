package com.pos.pos.domain;

import com.pos.pos.domain.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "company")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "company_code", unique = true, updatable = false)
    private String companyCode;


    @Column(name = "company_Name", nullable = false, unique = true, length = 100)
    private String companyName;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "company_fk", nullable = false)
//    private Company company;

    @Column(name = "is_root_company", nullable = false)
    private Boolean isRootCompany;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;
}
