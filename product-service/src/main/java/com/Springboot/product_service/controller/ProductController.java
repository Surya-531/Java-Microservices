package com.Springboot.product_service.controller;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Springboot.product_service.model.Product;
import com.Springboot.product_service.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service)
    {
        this.service=service;
    }
    
    @GetMapping("/all")
    public List<Product> getAll()
    {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id)
    {
        return service.getById(id).orElseThrow(()->new RuntimeException());
    }
    
    @PostMapping("/postproduct")
    public Product create(@RequestBody Product product)
    {
        return service.create(product);
    }

    @DeleteMapping
    public void delete(@PathVariable Long id)
    {
        service.delete(id);
    }
}
