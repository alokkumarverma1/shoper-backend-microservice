package com.shoper.product_service.controller;

import com.shoper.product_service.dto.Product;
import com.shoper.product_service.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;


    // add product
   @PostMapping("/addProduct")
    public ResponseEntity<?> addProduct(@RequestBody Product product){
       ResponseEntity<?> res = productService.addProduct(product);
       return res;
   }

  // get all product
    @GetMapping("/allProducts")
    public ResponseEntity<?> allProducts(){
    ResponseEntity<?> res = productService.getAllProducts();
        System.out.println(res);
    return res;
    };

}
