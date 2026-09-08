package com.example.productservice.services;

import com.example.productservice.exceptions.ProductNotFoundException;
import com.example.productservice.models.Category;
import com.example.productservice.models.Product;
import com.example.productservice.repositories.CategoryRepository;
import com.example.productservice.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("selfProductService")
//@Primary
public class SelfProductService implements ProductService {

    @Autowired
    private ProductRepository  productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Product> getAllProducts() {


        return productRepository.findAll();
    }

    @Override
    public Product getSingleProduct(Long productId) throws ProductNotFoundException {

        Optional<Product> productOptional = productRepository.findById(productId);
        if(productOptional.isEmpty()){
            throw new ProductNotFoundException(productId);
        }

        return productOptional.get();
    }

    @Override
    public Product createProduct(Product product) {
        //validations
//        if(product.getId() != null){
//            Optional<Product> productOptional = productRepository.findById(product.getId());
//            if(productOptional.isEmpty()){
//                throw new RuntimeException("Product with id " + product.getId() + " does not exist");
//            }
//        }

        // first set the internal object "category" and update prod with the saved category and then create prod,
        // AND hence need to check if the category already exists in the database or not, if not then create it and then set it to the product and then save the product
        Category category = product.getCategory();

        Optional<Category> categoryOptional = categoryRepository.findByTitle(category.getTitle());

        if(categoryOptional.isEmpty()){
            Category savedCategory = categoryRepository.save(category); // now this cat has id associated but earlier it did not have id associated
            product.setCategory(savedCategory);
        }

        return productRepository.save(product);
    }

    @Override
    public Product replaceProduct(Long productId, Product product) {
        return null;
    }
}
