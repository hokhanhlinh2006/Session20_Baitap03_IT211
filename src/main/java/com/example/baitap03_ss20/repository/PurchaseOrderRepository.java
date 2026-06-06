package com.example.baitap03_ss20.repository;

import com.example.baitap03_ss20.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PurchaseOrderRepository
        extends JpaRepository<PurchaseOrder, Long> {

    List<PurchaseOrder>
    findByUserUsername(String username);
}