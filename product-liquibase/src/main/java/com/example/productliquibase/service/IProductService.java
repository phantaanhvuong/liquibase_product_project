package com.example.productliquibase.service;

import com.example.productliquibase.entity.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IProductService{
    Page<Product> findAll(int page, int size, String search);
    Product findById(Long id);
    Product save(Product product);
    Product update(Long id, Product product);
    void delete(Long id);
}
