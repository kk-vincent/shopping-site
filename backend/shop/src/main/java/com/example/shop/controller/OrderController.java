package com.example.shop.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.shop.dto.OrderDto;
import com.example.shop.entity.Order;
import com.example.shop.service.OrderService;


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
      
      return order.creatOrder(dto);
  }
  

}
