package com.billingapp.billingsoftware.service;

import com.billingapp.billingsoftware.entity.Product;
import com.billingapp.billingsoftware.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository prepository;

    public ProductService(ProductRepository prepository) {
        this.prepository = prepository;
    }

    public List<Product> getAllProducts() {
        return prepository.findAll();
    }

    public Product createProduct(Product p) {
        try{
            prepository.save(p);
        }catch(Exception e){
            System.out.println(e);
        }
        return p;
    }

    public Product findProductById(int id) {
        try{
            return prepository.findById(id);
        }catch(Exception e){
            throw e;
        }
    }
    public Product deleteProductById(int id) {
        try{
            return prepository.deleteById(id);
        }
        catch(Exception e){
            throw e;
        }
    }
    public Product updateById(int id, Product p) {
        Product existingProduct = findProductById(id);

        if (existingProduct != null) {
            existingProduct.setProductPrice(p.getProductPrice());
            existingProduct.setStockQuantity(p.getStockQuantity());
            return existingProduct;
        } else {
            throw new RuntimeException("Product not found");
        }
    }


}


