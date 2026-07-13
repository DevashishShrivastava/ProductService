package com.example.productservice.dtos;

import lombok.Data;

@Data
public class FakeStoreProductDto {

    private Long id;
    private String title;
    private String description;
    private Double price;
    private String image;
    private String category;
}
