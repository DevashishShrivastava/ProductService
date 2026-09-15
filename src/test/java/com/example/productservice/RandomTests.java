package com.example.productservice;

import com.example.productservice.controllers.ProductController;
import com.example.productservice.exceptions.ProductNotFoundException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RandomTests {

    private ProductController productController;

    //Test Case - method that tests a specific functionality of the code and
    // executes automatically at the time of building or deployment of the application

    @Test
    public void sampleTest(){

        //arrange
        int a = 10;
        int b = 7;

        //act
        int sum = a + b; // actual output

        //assert
        // assert sum == 10; expected output - but this does not tell us what is the actual output and what is the expected output
        assertEquals(17, sum); // expected output, actual output - this tells us what

        //assertNotEquals(20, sum); // expected output, actual output - this tells us what

        //assertNotNull(sum); // expected output, actual output - this tells us what

        /*assertThrows(
                ProductNotFoundException.class,
                () -> {
                    productController.getSingleProduct(100L); // this is the actual output that we are testing
                }
        ) */

        /*
        assertTimeout(
                java.time.Duration.ofSeconds(5),
                () -> productController.getSingleProduct(10L)
        );
        */
    }
}


/*
    A : Arrange input params
    A : Act means call the method that you want to test
    A : Assert means check the actual output of the method with expected output

    Create call and compare the actual output with expected output
 */