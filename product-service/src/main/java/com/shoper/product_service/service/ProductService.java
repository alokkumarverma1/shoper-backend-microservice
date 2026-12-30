package com.shoper.product_service.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.shoper.product_service.dto.Product;
import com.shoper.product_service.dto.ProductSpecification;
import com.shoper.product_service.entity.ProductEntity;
import com.shoper.product_service.entity.ProductSpecificationEntity;
import com.shoper.product_service.repo.ProductRepo;
import com.shoper.product_service.repo.ProductSpecificationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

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
            productSpecification.setData(dat.getData());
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

    // upload image in cloudDiary service
    private Map<String , String> UploadImage(MultipartFile multipartFile){
       try{ Map result = cloudinary.uploader().upload(
                   multipartFile.getBytes(),
                   ObjectUtils.asMap(
                         "folder", "shoper/products",
                           "resource_type", "image")
                   );
           Map<String , String > data = new HashMap();
           data.put("url" , result.get("secure_url").toString());
           data.put("id", result.get("public_id").toString());
          return data;
       }catch (Exception e){
           throw new RuntimeException("Image upload failed: " + e.getMessage());
       }
    }


    // update product
    public ResponseEntity<?> updateProduct(Product product , MultipartFile file){

        Optional<ProductEntity> data = productRepo.findById(product.getId());
        if(data.isEmpty()){
            return ResponseEntity.badRequest().body("product not found");
        }
        if(data.isPresent()){
            ProductEntity  existingProduct = data.get();
            existingProduct.setName(product.getName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setCategory(product.getCategory());
            existingProduct.setSubCategory(product.getSubCategory());
            existingProduct.setBrand(product.getBrand());
            existingProduct.setStatus(product.getStatus());
            // Update price and stock
            existingProduct.setRegularPrice(product.getRegularPrice());
            existingProduct.setSalePrice(product.getSalePrice());
            existingProduct.setStock(product.getStock());
            // Update additional information
            existingProduct.setWeight(product.getWeight());
            existingProduct.setWarranty(product.getWarranty());
            existingProduct.setReturnPolicy(product.getReturnPolicy());
            // upload image
            if(file != null){
                Map<String , String > d = UploadImage(file);
                existingProduct.setImageUrl(d.get("url"));
                existingProduct.setPublicId(d.get("id"));
            }

            // specification
            existingProduct.getSpecifications().clear();
            if(product.getSpecifications() != null){
                for(ProductSpecification specification : product.getSpecifications()){
                    ProductSpecificationEntity p = new ProductSpecificationEntity();
                    p.setKey(specification.getKey());
                    p.setData(specification.getData());
                    p.setProduct(existingProduct);
                    existingProduct.getSpecifications().add(p);
                   }
            }
            productRepo.save(existingProduct);
        }
     return ResponseEntity.ok().body("update success");
    }

    // delete product
    public ResponseEntity<?> deleteProduct(Long id){
        Optional<ProductEntity> data = productRepo.findById(id);
        if(data.isEmpty()){
             return ResponseEntity.badRequest().body("product not found");
        }
       try{
           Map result = cloudinary.uploader().destroy(
                   data.get().getPublicId(),
                   ObjectUtils.emptyMap()
           );
       }catch (Exception e){
          throw new RuntimeException("delete image failed");
       }
       productRepo.deleteById(id);
       return ResponseEntity.ok().body("product delete");
    }








    // end

}