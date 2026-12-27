package com.shoper.product_service.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
@Data
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 2000)
    private String description;

    private String category;

    private String brand;

    @Column(unique = true)
    private String sku;

    private Double regularPrice;

    private Double salePrice;

    private Integer stock;

    private String status;

    private Double weight;

    private String warranty;

    private String returnPolicy;
    @Column(length = 1000)
    private String imageUrl;
}