package com.example.baitap03_ss20.controller;

import com.example.baitap03_ss20.dto.
        OrderSummaryDTO;
import com.example.baitap03_ss20.service.
        OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/my-summary")
    public OrderSummaryDTO mySummary() {

        return orderService.mySummary();
    }
}