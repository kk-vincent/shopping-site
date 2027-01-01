package com.example.shop.dto;

import java.util.List;

public record OrderDto(Long memberId,List<OrderItemDto> items) {
  
}
