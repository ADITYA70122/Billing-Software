package com.billingapp.billingsoftware.repository;

import com.billingapp.billingsoftware.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {
    private final ArrayList<Product> list = new ArrayList<>();

    public List<Product> findAll() {
        return list;
    }

    public Product findById(int id) {
        return list.stream()
                .filter(p -> p.getProductId() == id)
                .findFirst()
                .orElse(null);
    }
    public void save(Product p) {
        list.add(p);
    }
    public Product deleteById(int id) {
        Product p = new Product();
        //m1
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getProductId() == id) {
                p = list.get(i);
                list.remove(i);
            }

        }
        return p;
        //m2
        //List Collection->removeif().list.removeIf(product->product.getProductId()==Id);
    }
    public Product updateById(int id,Product p) {
        Product existingProduct = findById(id);
        if(existingProduct != null) {
            existingProduct.setProductPrice(p.getProductPrice());
            existingProduct.setStockQuantity(p.getStockQuantity());
            return p;
        }
        else  {
            throw new RuntimeException("Product not found");
        }
    }

//    public List<Product> searchByName(String name) {
//        return list.stream().filter((product -> product.getProductName().toLowerCase()
//               .contains(name.toLowerCase())).toList();
//    }



}
