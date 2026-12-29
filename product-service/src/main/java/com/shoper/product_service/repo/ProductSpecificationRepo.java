package com.shoper.product_service.repo;

import com.shoper.product_service.entity.ProductSpecificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductSpecificationRepo extends JpaRepository<ProductSpecificationEntity, Long> {
}
