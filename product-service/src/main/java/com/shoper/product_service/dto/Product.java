package com.shoper.product_service.dto;

import lombok.Data;

@Data
public class Product {

    private String name;
    private String description;
    private String category;
    private String brand;
    private String sku;

    private Double regularPrice;
    private Double salePrice;

    private Integer stock;
    private String status;

    private Double weight;
    private String warranty;
    private String returnPolicy;
}