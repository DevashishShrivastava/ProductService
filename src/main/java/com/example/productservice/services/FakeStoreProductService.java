package com.example.productservice.services;

import com.example.productservice.dtos.FakeStoreProductDto;
import com.example.productservice.exceptions.ProductNotFoundException;
import com.example.productservice.models.Category;
import com.example.productservice.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("fakeStoreProductService")
public class FakeStoreProductService implements ProductService {

    @Autowired
    private RestTemplate restTemplate;


    @Override
    public List<Product> getAllProducts() {

        //url - https://fakestoreapi.com/products

        ResponseEntity<FakeStoreProductDto[]> responseEntity = restTemplate.getForEntity("https://fakestoreapi.com/products",
                FakeStoreProductDto[].class);
        FakeStoreProductDto[] fakeStoreProductDtos = responseEntity.getBody();

        List<Product> products = new ArrayList<>();
        for (FakeStoreProductDto fakeStoreProductDto : fakeStoreProductDtos) {
            products.add(convertFakeStoreProductDtoToFakeStoreProduct(fakeStoreProductDto));
        }
        return products;
    }

    @Override
    public Product getSingleProduct(Long productId) throws ProductNotFoundException {

        //url = https://fakestoreapi.com/products/id


        ResponseEntity<FakeStoreProductDto> responseEntity = restTemplate.getForEntity(
            "https://fakestoreapi.com/products/" + productId,
            FakeStoreProductDto.class
        );


        FakeStoreProductDto fakeStoreProductDto = responseEntity.getBody();

        if(fakeStoreProductDto == null) {
            throw new ProductNotFoundException(productId);
        }


        Product product = convertFakeStoreProductDtoToFakeStoreProduct(fakeStoreProductDto);

        return product;
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }

    @Override
    public Product replaceProduct(Long productId, Product product) {
        return null;
    }

    private Product convertFakeStoreProductDtoToFakeStoreProduct(FakeStoreProductDto fakeStoreProductDto) {
        /*if (fakeStoreProductDto == null) {
            return null;
        }*/
        Product product = new Product();
        product.setId(fakeStoreProductDto.getId());
        product.setTitle(fakeStoreProductDto.getTitle());
        product.setDescription(fakeStoreProductDto.getDescription());
        product.setPrice(fakeStoreProductDto.getPrice());
        product.setImageUrl(fakeStoreProductDto.getImage());
        Category category = new Category();
        category.setTitle(fakeStoreProductDto.getCategory());
        product.setCategory(category);
        return product;
    }
}
