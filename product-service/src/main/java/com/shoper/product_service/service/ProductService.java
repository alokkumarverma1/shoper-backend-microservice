package com.shoper.product_service.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.shoper.product_service.dto.Product;
import com.shoper.product_service.entity.ProductEntity;
import com.shoper.product_service.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public class ProductService {

    @Autowired
    private Cloudinary cloudinary;
    @Autowired
    private ProductRepo productRepo;

    // add product
    public ResponseEntity<?> addProduct(Product product){
        ProductEntity product1 = new ProductEntity();
        product1.setName(product.getName());
        product1.setDescription(product.getDescription());
        product1.setCategory(product.getCategory());
        product1.setBrand(product.getBrand());
        product1.setSku(product.getSku());
        product1.setRegularPrice(product.getRegularPrice());
        product1.setSalePrice(product.getSalePrice());
        product1.setStock(product.getStock());
        product1.setStatus(product.getStatus());
        product1.setWeight(product.getWeight());
        product1.setWarranty(product.getWarranty());
        product1.setReturnPolicy(product.getReturnPolicy());
        productRepo.save(product1);
        return ResponseEntity.ok().body("Product add success");
    }

}