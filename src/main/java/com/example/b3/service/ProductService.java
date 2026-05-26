package com.example.b3.service;

import com.example.b3.dto.ProductRequest;
import com.example.b3.entity.Product;
import com.example.b3.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public Product createProduct(ProductRequest request) {
        Product p = Product.builder()
                .name(request.getName())
                .quantity(request.getQuantity())
                .sku(request.getSku())
                .build();
        return productRepository.save(p);
    }
}
