package com.pos.pos.domain;

import com.pos.pos.domain.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "product")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    private String brand;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_fk", nullable = false)
    private Company company;

    @Column(length = 255)
    private String description;

    @Column(nullable = false)
    private Float price;

    @Column(name = "mrp")
    private Float mrp;

    @Column(name = "discount")
    private Float discount;

    @Column(name = "hsn_code")
    private String hsnCode;

    @Column(name = "unit", nullable = false)
    private String unit; // e.g. kg, pcs, litre

    @Column(name = "min_stock")
    private Integer minStock;

    @Column(name = "weight")
    private Float weight;

    @Column(name = "weight_unit")
    private String weightUnit;

    @Column(name = "dimensions")
    private String dimensions;

    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id")
    private ProductCategory category;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;
}
