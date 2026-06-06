package com.example.baitap03_ss20.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class OrderSummaryDTO {

    private Double totalSpent;

    private List<String> purchasedItems;
}