package com.example.shop.dto;
import java.time.LocalDateTime;

public record OrderResponse(Long id,Integer totalAmount,String status,LocalDateTime createdAt) {
  
}
