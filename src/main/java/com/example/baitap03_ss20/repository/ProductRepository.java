package com.example.baitap03_ss20.repository;

import com.example.baitap03_ss20.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}