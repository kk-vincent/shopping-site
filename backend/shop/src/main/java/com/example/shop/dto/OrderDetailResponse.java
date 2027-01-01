package com.example.shop.dto;

import java.time.LocalDateTime;
import java.util.List;

public record OrderDetailResponse(Long id,Integer totalAmount,String status,LocalDateTime createdAt,List<OrderItemResponse> items) {
}
