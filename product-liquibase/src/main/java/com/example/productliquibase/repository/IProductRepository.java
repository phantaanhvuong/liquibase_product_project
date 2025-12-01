package com.example.productliquibase.repository;

import com.example.productliquibase.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProductRepository extends JpaRepository<Product,Long>{
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
