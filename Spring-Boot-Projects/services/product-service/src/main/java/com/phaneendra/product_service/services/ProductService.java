package com.phaneendra.product_service.services;

import com.phaneendra.product_service.exceptions.ProductNotFoundException;
import com.phaneendra.product_service.models.Product;
import com.phaneendra.product_service.repositories.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;



public interface ProductService {
    Product getProduct(long id) throws ProductNotFoundException;
}
