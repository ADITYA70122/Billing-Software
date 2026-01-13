package com.billingapp.billingsoftware.controller;

import com.billingapp.billingsoftware.entity.Product;
import com.billingapp.billingsoftware.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private ProductService pService;
    public ProductController(ProductService pService) {
        this.pService = pService;
    }
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<Product>> getAllProducts() {
        try {
            return new ResponseEntity<>(pService.getAllProducts(), HttpStatus.OK);
        }catch(Exception e){
            return ResponseEntity.badRequest().build();
        }
    }
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Product> createProduct(@RequestBody Product p) {
        return  new ResponseEntity<>(pService.createProduct(p), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        try{
            return new ResponseEntity<>(pService.deleteProductById(id), HttpStatus.OK);
        }catch(Exception e){
            return ResponseEntity.badRequest().build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable int id,
            @RequestParam double productPrice,
            @RequestParam int stockQuantity) {

        Product p = new Product();   // uses default constructor
        p.setProductPrice(productPrice);
        p.setStockQuantity(stockQuantity);

        Product updatedProduct = pService.updateById(id, p);
        return ResponseEntity.ok(updatedProduct);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Product> deleteProductById(@PathVariable int id) {
        try{
            return new ResponseEntity<>(pService.deleteProductById(id), HttpStatus.OK);
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

}
