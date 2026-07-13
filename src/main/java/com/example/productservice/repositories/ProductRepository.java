package com.example.productservice.repositories;

import com.example.productservice.models.Product;
import com.example.productservice.projections.ProductWithTitleAndPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findById(long id);
    List<Product> findByTitleIgnoreCase(String title);
    List<Product> findByPriceBetween(Double priceStart, Double priceEnd);
    List<Product> findByTitleContainsIgnoreCaseAndPriceBetween(String title, Double priceStart, Double priceEnd);

    List<Product> findByCreatedAtBetween(Date createdAtStart, Date createdAtEnd);

    void deleteById(long id);

    Product save(Product product);

    @Query(value = "select p.title, p.price from products p where p.id = 2", nativeQuery = true) //HQL
    List<ProductWithTitleAndPrice> findTitleAndPriceById();


    //if you want to filter based on the inner object lets say category title inside product then you use underscore _
    Optional<Product> findByCategory_Title(String categoryTitle);
}
