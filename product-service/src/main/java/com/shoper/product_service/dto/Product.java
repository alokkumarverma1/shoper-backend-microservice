
package com.shoper.product_service.dto;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class Product {

    // Basic Information
    private Long id;
    private String name;
    private String description;
    private String category;
    private String subCategory;
    private String brand;
    // Pricing
    private Double regularPrice;
    private Double salePrice;
    private String status;
    // Inventory
    private Integer stock;
    // Product Details
    private Double weight;
    private String warranty;
    private String returnPolicy;
    // Tags
    private List<String> tags;
    // Specifications
    private List<ProductSpecification> specifications;
}
