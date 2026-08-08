package com.globalmarket.backend.controller;


import com.globalmarket.backend.model.Product;
import com.globalmarket.backend.repository.ProductRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins="http://localhost:3000")
public class ProductController {



private final ProductRepository repository;



public ProductController(ProductRepository repository){

    this.repository = repository;

}




@GetMapping
public List<Product> getProducts(){

    return repository.findAll();

}





@GetMapping("/{id}")
public Product getProduct(
@PathVariable Long id){

    return repository.findById(id)
    .orElse(null);

}

@PostMapping
public Product createProduct(
@RequestBody Product product){

    return repository.save(product);

}

@PutMapping("/{id}")
public Product updateProduct(
@PathVariable Long id,
@RequestBody Product product){


    Product existing =
    repository.findById(id)
    .orElseThrow();


    existing.setName(product.getName());

    existing.setDescription(product.getDescription());

    existing.setCategory(product.getCategory());

    existing.setPrice(product.getPrice());

    existing.setStock(product.getStock());

    existing.setImageUrl(product.getImageUrl());


    return repository.save(existing);

}





@DeleteMapping("/{id}")
public void deleteProduct(
@PathVariable Long id){

    repository.deleteById(id);

}


}