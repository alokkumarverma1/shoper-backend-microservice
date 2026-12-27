package com.shoper.product_service.repo;

import com.shoper.product_service.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<ProductEntity , Long> {
}
