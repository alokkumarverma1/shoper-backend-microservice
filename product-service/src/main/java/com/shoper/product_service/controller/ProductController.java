package com.shoper.product_service.controller;

import com.shoper.product_service.dto.Product;
import com.shoper.product_service.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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

   // update product
    @PostMapping("/updateProduct")
    public ResponseEntity<?> updateProduct(@RequestPart("product") Product product , @RequestPart(value = "image" , required = false) MultipartFile file){
        ResponseEntity<?> res = productService.updateProduct(product , file);
       return res;
    }

    // delete product
    @PostMapping("/deleteProduct")
    public ResponseEntity<?> deleteProduct(@RequestBody Long id){
        ResponseEntity<?> res =productService.deleteProduct(id);
       return res;
    };

}
