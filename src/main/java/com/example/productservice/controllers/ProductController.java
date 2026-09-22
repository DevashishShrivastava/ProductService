package com.example.productservice.controllers;

import com.example.productservice.commons.AuthCommons;
import com.example.productservice.exceptions.ProductNotFoundException;
import com.example.productservice.models.Product;
import com.example.productservice.services.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    // this is a new get single product api where we are sending token in the request and if validated we return
    // the product or else we tell token invalid
    @GetMapping("/{productId}/{tokenValue}")
    public ResponseEntity<Product> getSingleProduct(@PathVariable Long productId, @PathVariable String tokenValue) throws ProductNotFoundException {

        System.out.println("DEBUG");

        Product product = null;
        ResponseEntity<Product> response = null;

        if(AuthCommons.validateToken(tokenValue)){
            product = productService.getSingleProduct(productId);
            response = new ResponseEntity<>(product, HttpStatus.OK);
        }
        else {
            response = new ResponseEntity<>(product, HttpStatus.UNAUTHORIZED);
        }

        return response;

        // currently we made two microservices tightly coupled but in real prod we use message queues

        // Also two services cannot run on the same port so changed this services port to 9090 in app prop
    }

//    This is the original get single product api, above this is a new api to test token functionality

//    @GetMapping("/{productId}")
//    public Product getSingleProduct(@PathVariable Long productId) throws ProductNotFoundException {
//
//        System.out.println("DEBUG");
//
//        Product product = productService.getSingleProduct(productId);
//        product.setTitle(product.getTitle() + " - modified by controller"); // now here we changed the title
//        return product; // but we are returning the same object reference of product which is returned by the service layer
//        // , so the test case will pass because we are checking the reference of the object and not the value of the object
//    }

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
