package com.example.baitap03_ss20.service;

import com.example.baitap03_ss20.dto.OrderSummaryDTO;
import com.example.baitap03_ss20.entity.PurchaseOrder;
import com.example.baitap03_ss20.repository.
        PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.
        Authentication;
import org.springframework.security.core.context.
        SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final PurchaseOrderRepository
            orderRepository;

    public OrderSummaryDTO mySummary() {

        Authentication authentication =
                SecurityContextHolder

                        .getContext()

                        .getAuthentication();

        String username =
                authentication.getName();

        List<PurchaseOrder> orders =

                orderRepository
                        .findByUserUsername(
                                username
                        );

        List<PurchaseOrder> completedOrders =

                orders.stream()

                        .filter(order ->
                                "COMPLETED".equals(
                                        order.getStatus()
                                ))

                        .toList();

        Double totalSpent =

                completedOrders

                        .stream()

                        .flatMap(order ->
                                order.getItems()
                                        .stream())

                        .mapToDouble(item ->
                                item.getQuantity()
                                        * item.getUnitPrice())

                        .sum();

        List<String> purchasedItems =

                completedOrders

                        .stream()

                        .flatMap(order ->
                                order.getItems()
                                        .stream())

                        .map(item ->
                                item.getProduct()
                                        .getName())

                        .distinct()

                        .toList();

        return OrderSummaryDTO

                .builder()

                .totalSpent(totalSpent)

                .purchasedItems(
                        purchasedItems
                )

                .build();
    }
}