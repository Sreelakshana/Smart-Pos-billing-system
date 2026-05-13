package com.billing.demo.system.Service;


import com.billing.demo.system.Repository.ProductRepository;
import com.billing.demo.system.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public void saveProduct(Product product) {
        repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public void updateProduct(Product product) {
        repo.save(product);
    }


    public List<Product>searchProducts(String keyword){
    return repo.findByNameContaining(keyword);
    }

    public void reduceStock(int productId,int quantity){
        Product product=repo.findById(productId).orElse(null);

        if (product !=null){
            int updatedStock=product.getStock()-quantity;
            if(updatedStock >=0){
                product.setStock(updatedStock);
                repo.save(product);
            }
        }
    }
}
