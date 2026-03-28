package com.murilo.product_api.repository;

import com.murilo.product_api.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {

    private List<Product> productList = new ArrayList<>();


    public List<Product> getListAll() {
        return productList;
    }

    public Product createNewProduct(Product product) {
        productList.add(product);
        return product;
    }

    public Optional<Product> getProductById(String id) {
        for (Product product : productList) {
            if(product.getId().equals(id)) {
                return Optional.of(product);
            }
        }
        return Optional.empty();
    }
}

