package com.globalmarket.backend.service;

import com.globalmarket.backend.model.Product;
import com.globalmarket.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {


    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public List<Product> getAllProducts(){

        return productRepository.findAll();

    }


    public Product getProductById(Long id){

        return productRepository.findById(id)
                .orElse(null);

    }


    public Product saveProduct(Product product){

        return productRepository.save(product);

    }


    public void deleteProduct(Long id){

        productRepository.deleteById(id);

    }
public Product updateProduct(Long id, Product product){

    Product existing = productRepository
            .findById(id)
            .orElseThrow();


    existing.setName(product.getName());
    existing.setDescription(product.getDescription());
    existing.setCategory(product.getCategory());
    existing.setPrice(product.getPrice());
    existing.setStock(product.getStock());
    existing.setImageUrl(product.getImageUrl());


    return productRepository.save(existing);

}
}