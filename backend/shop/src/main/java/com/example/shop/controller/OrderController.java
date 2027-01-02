package com.example.shop.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.shop.dto.OrderResponse;
import com.example.shop.dto.OrderDto;
import com.example.shop.entity.Order;
import com.example.shop.service.OrderService;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.shop.dto.OrderDetailResponse;


@RestController
@RequestMapping("/api/orders")
public class OrderController {
  private OrderService order;

  public OrderController(OrderService order){
    this.order=order;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Order create(@RequestBody OrderDto dto) {
      
      return order.createOrder(dto);
  }

  @GetMapping
  public List<OrderResponse> getOrders(@RequestParam Long memberId){
    return order.getOrders(memberId);
  }
  
  @GetMapping("/{id}")
  public OrderDetailResponse getOrderDetail(@PathVariable Long id){
    return order.getOrderDetail(id);
  }

  @PostMapping("/{id}/cancel")
  public void cancel(@PathVariable Long id){
    order.cancelOrder(id);
  }
}
