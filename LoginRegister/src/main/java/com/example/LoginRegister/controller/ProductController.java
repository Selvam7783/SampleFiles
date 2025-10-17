package com.example.LoginRegister.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.LoginRegister.model.Product;
import com.example.LoginRegister.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {
	private final ProductRepository repo;
    public ProductController(ProductRepository repo) { this.repo = repo; }

    // view — any authenticated user (USER or ADMIN)
    @GetMapping
    public List<Product> getAll() { return repo.findAll(); }

    // add — ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Product add(@RequestBody Product product) { return repo.save(product); }

    // update — ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product p) {
        return repo.findById(id).map(existing -> {
            existing.setName(p.getName());
            existing.setDescription(p.getDescription());
            existing.setPrice(p.getPrice());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Product not found"));
    }
}
