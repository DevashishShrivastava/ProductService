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
public interface  ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findById(long id);
    List<Product> findByTitleIgnoreCase(String title);
    List<Product> findByPriceBetween(Double priceStart, Double priceEnd);
    List<Product> findByTitleContainsIgnoreCaseAndPriceBetween(String title, Double priceStart, Double priceEnd);

    List<Product> findByCreatedAtBetween(Date createdAtStart, Date createdAtEnd);

    void deleteById(long id);

    Product save(Product product);

    //this is a projection interface, so jpa maps the result of the query to the projection interface fields, so we can use this interface to get only the fields we want from the product entity
    //so here if we have the projection interface ProductWithTitleAndPrice with only title and price fields, then we can use it to get only those fields from the product entity
    //here native query is used to write the query in sql instead of Hql, so we can use the table name and column names instead of entity name and field names
    @Query(value = "select p.title, p.price from products p where p.id = 2", nativeQuery = true) //HQL
    List<ProductWithTitleAndPrice> findTitleAndPriceById();


    //if you want to filter based on the inner object lets say category title inside product then
    // hibernate provides you default way using underscore _ , where this hibernate will automatically run a join query and
    // join the category table and filter based on the title of the category, so here we are filtering based on the title of the category inside product entity
    Optional<Product> findByCategory_Title(String categoryTitle);
}
