package com.example.productservice.controllers;

import com.example.productservice.exceptions.ProductNotFoundException;
import com.example.productservice.models.Product;
import com.example.productservice.services.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping("/{productId}")
    public Product getSingleProduct(@PathVariable Long productId) throws ProductNotFoundException {

        System.out.println("DEBUG");

        Product product = productService.getSingleProduct(productId);
        product.setTitle(product.getTitle() + " - modified by controller"); // now here we changed the title
        return product; // but we are returning the same object reference of product which is returned by the service layer
        // , so the test case will pass because we are checking the reference of the object and not the value of the object
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @PostMapping()
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable("id") Long productId, @RequestBody Product product) {
        return null;
    }
}
