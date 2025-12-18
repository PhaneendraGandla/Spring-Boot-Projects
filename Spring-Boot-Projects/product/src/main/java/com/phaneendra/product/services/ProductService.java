package com.phaneendra.product.services;

import com.phaneendra.product.exceptions.ProductNotFoundException;
import com.phaneendra.product.models.Product;
import com.phaneendra.product.repositories.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;



public interface ProductService {
    Product getProduct(long id) throws ProductNotFoundException;
}
