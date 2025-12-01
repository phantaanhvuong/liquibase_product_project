package com.example.productliquibase.service;

import com.example.productliquibase.entity.Product;
import com.example.productliquibase.repository.IProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductService implements IProductService {

    private final IProductRepository repo;

    @Override
    public Page<Product> findAll(int page, int size, String search) {
        Pageable pageable = PageRequest.of(page, size);
        if (search.isEmpty()) return repo.findAll(pageable);
        return repo.findByNameContainingIgnoreCase(search, pageable);
    }

    @Override
    public Product findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public Product save(Product product) {
        return repo.save(product);
    }

    @Override
    public Product update(Long id, Product product) {
        Product p = findById(id);
        p.setName(product.getName());
        p.setPrice(product.getPrice());
        p.setQuantity(product.getQuantity());
        p.setDescription(product.getDescription());
        return repo.save(p);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
