package com.example.baitap03_ss20.repository;

import com.example.baitap03_ss20.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository
        extends JpaRepository<OrderItem, Long> {
}