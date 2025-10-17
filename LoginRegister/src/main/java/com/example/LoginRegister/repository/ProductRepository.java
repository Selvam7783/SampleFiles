package com.example.LoginRegister.repository;

import com.example.LoginRegister.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> { }

