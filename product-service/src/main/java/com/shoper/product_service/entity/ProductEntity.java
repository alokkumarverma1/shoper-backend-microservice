
package com.shoper.product_service.entity;

import jakarta.persistence.*;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Column(length = 2000)
    private String description;
    private String category;
    private String subCategory;
    private String brand;
    private Double regularPrice;
    private Double salePrice;
    private Integer stock;
    private String status;
    private Double weight;
    private String warranty;
    private String returnPolicy;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private List<String> tags;

    @OneToMany( mappedBy = "product",  cascade = CascadeType.ALL,  orphanRemoval = true)
    private List<ProductSpecificationEntity> specifications;

    @Column(length = 1000)
    private String imageUrl;
    private String publicId;
}
