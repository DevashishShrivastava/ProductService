package com.example.productservice.controllers;

import com.example.productservice.exceptions.ProductNotFoundException;
import com.example.productservice.models.Product;
import com.example.productservice.services.ProductService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class ProductControllerTest {

    //we will use the real object of product controller since we are testing the controller class and not the service class

    @Autowired
    private ProductController productController;

//    @MockitoBean
//    // but we will use the mock object of product service since we are testing the controller class and not the service class
//    private ProductService productService; // so this is a mock object of product service and we will use this mock object to test the controller class
//
//    @Test
//    public void testGetSingleProductPositive() throws ProductNotFoundException {
//
//        //arrange
//        Long productId = 10L;
//
//          //now mock the product service to return a product when getSingleProduct is called with productId 10L
//        Product expectedProduct = new Product();
//        expectedProduct.setId(productId);
//        expectedProduct.setTitle("Test Product");
//        expectedProduct.setDescription("Test Description");
//        expectedProduct.setPrice(100.0);
//
//        when(productService.getSingleProduct(productId)).thenReturn(expectedProduct);
//
//
//        //act
//        // call the controller method and get the actual product but in the
//        // controller method we are modifying the title of the product so will the test pass or fail?
//        // it will Pass because just the title is modified in the controller method and we are checking the expected product reference
//        // to the actual product reference in the test case
//        Product actualProduct = productController.getSingleProduct(productId);
//
//        //assert - message will be thrown if the assertion fails
//        assertEquals(expectedProduct, actualProduct, "The returned product does not match the expected product.");
//
//
//    }
//
//    @Test
//    public void testGetSingleProductInvalidId() throws ProductNotFoundException {
//        // Arrange
//        Long invalidProductId = -1L;
//
//        // Mock the productService to throw ProductNotFoundException when getSingleProduct is called with invalidProductId
//        when(productService.getSingleProduct(invalidProductId)).thenThrow(new ProductNotFoundException(invalidProductId));
//
//        // Act & Assert
//        assertThrows(ProductNotFoundException.class,
//                () -> productController.getSingleProduct(invalidProductId),
//                "Expected ProductNotFoundException to be thrown for invalid product ID.");
//    }
//
//    @Test
//    public void testGetAllProducts() throws ProductNotFoundException {
//
//        // Arrange
//        List<Product> expectedProducts = new ArrayList<>();
//        Product product1 = new Product();
//        product1.setId(1L);
//        product1.setTitle("Product 1");
//        product1.setDescription("Description 1");
//        product1.setPrice(10.0);
//
//        Product product2 = new Product();
//        product2.setId(2L);
//        product2.setTitle("Product 2");
//        product2.setDescription("Description 2");
//        product2.setPrice(20.0);
//
//        expectedProducts = List.of(product1, product2);
//
//        // Mock the productService to return the expected products when getAllProducts is called
//        when(productService.getAllProducts()).thenReturn(expectedProducts);
//
//        // Act
//        List<Product> actualProducts = productController.getAllProducts();
//
//        // Assert
//        assertArrayEquals(expectedProducts.toArray(), actualProducts.toArray(), "The returned products do not match the expected products.");
//    }
//
//
}