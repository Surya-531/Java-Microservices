package com.Springboot.product_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Springboot.product_service.model.Product;
import com.Springboot.product_service.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository)
    {
        this.repository=repository;
    }

    public List<Product> getAll()
    {
        return repository.findAll();
    }

    public Optional <Product> getById(Long id)
    {
        return repository.findById(id);
    }

    public Product create(Product product)
    {
        return repository.save(product);
    }

    public void delete(long id)
    {
        repository.deleteById(id);
    }
}
