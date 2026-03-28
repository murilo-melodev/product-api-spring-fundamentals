package com.murilo.product_api.service;

import com.murilo.product_api.model.Product;
import com.murilo.product_api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product getProduct(String id) {
        if (productRepository.getProductById(id).isPresent()) {
            return productRepository.getProductById(id).get();
        }
        return null;
    }

    public List<Product> listAllProducts() {
        return productRepository.getListAll();
    }

    public Product createNewProduct(Product product) {
        return productRepository.createNewProduct(product);
    }
}
