package com.globalmarket.backend.controller;


import com.globalmarket.backend.model.Product;
import com.globalmarket.backend.service.ProductService;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/admin/products")
@CrossOrigin(origins="http://localhost:3000")
public class AdminProductController {


    private final ProductService productService;


    public AdminProductController(
            ProductService productService
    ){
        this.productService = productService;
    }



    @PostMapping
    public Product addProduct(
            @RequestBody Product product
    ){

        return productService.saveProduct(product);

    }



    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id
    ){

        productService.deleteProduct(id);

        return "Deleted successfully";

    }

}