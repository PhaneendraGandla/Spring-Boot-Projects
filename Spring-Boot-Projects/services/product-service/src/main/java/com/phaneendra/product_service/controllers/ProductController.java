package com.phaneendra.product_service.controllers;

import com.phaneendra.product_service.exceptions.ProductNotFoundException;
import com.phaneendra.product_service.models.Product;
import com.phaneendra.product_service.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    @Qualifier("dbimpl")
    private ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable long id) throws ProductNotFoundException {
        Product product = productService.getProduct(id);
        return ResponseEntity.ok(product);
    }
}

