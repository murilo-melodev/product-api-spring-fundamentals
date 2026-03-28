package com.murilo.product_api.controller;

import com.murilo.product_api.model.Product;
import com.murilo.product_api.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping
    public List<Product> getProduct() {
        return productService.listAllProducts();
    }

    @PostMapping
    public Product createNewProduct (@RequestBody Product product) {
        return productService.createNewProduct(product);
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable String id) {
        return productService.getProduct(id);
    }


}
