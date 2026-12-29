package com.shoper.product_service.service;

import com.cloudinary.Cloudinary;
import com.shoper.product_service.dto.Product;
import com.shoper.product_service.dto.ProductSpecification;
import com.shoper.product_service.entity.ProductEntity;
import com.shoper.product_service.entity.ProductSpecificationEntity;
import com.shoper.product_service.repo.ProductRepo;
import com.shoper.product_service.repo.ProductSpecificationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private Cloudinary cloudinary;
    @Autowired
    private ProductRepo productRepo;
    @Autowired
    protected ProductSpecificationRepo productSpecificationRepo;

    // add product
    public ResponseEntity<?> addProduct(Product product){
        ProductEntity product1 = new ProductEntity();
        product1.setName(product.getName());
        product1.setDescription(product.getDescription());
        product1.setName(product.getName());
        product1.setDescription(product.getDescription());
        product1.setCategory(product.getCategory());
        product1.setSubCategory(product.getSubCategory());
        product1.setBrand(product.getBrand());
        product1.setRegularPrice(product.getRegularPrice());
        product1.setSalePrice(product.getSalePrice());
        product1.setStock(product.getStock());
        product1.setWeight(product.getWeight());
        product1.setWarranty(product.getWarranty());
        product1.setReturnPolicy(product.getReturnPolicy());
        product1.setStatus("Pending");
        // Tags: products table ke JSONB column mein
        product1.setTags(product.getTags());
        // specification
        List<ProductSpecificationEntity> p = new ArrayList<>();
        product.getSpecifications().forEach(dat -> {
            ProductSpecificationEntity productSpecification = new ProductSpecificationEntity();
            productSpecification.setKey(dat.getKey());
            productSpecification.setData(dat.getValue());
            productSpecification.setProduct(product1);
            p.add(productSpecification);
        });
        product1.setSpecifications(p);
        productRepo.save(product1);
        return  ResponseEntity.ok().body("add success");
    };



    // all products
    public ResponseEntity<?> getAllProducts(){
        List<ProductEntity> data = productRepo.findAll();
        return ResponseEntity.ok().body(data);
    }





    // end

}