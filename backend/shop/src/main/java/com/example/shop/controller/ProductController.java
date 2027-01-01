package com.example.shop.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.shop.entity.Product;
import com.example.shop.repository.ProductRepository;
import com.example.shop.service.OrderService;



@RestController
@RequestMapping("/api/products")
public class ProductController {
  private final OrderService orderService;
  private final ProductRepository productRepo;

  public ProductController(ProductRepository productRepo, OrderService orderService){
    this.productRepo=productRepo;
    this.orderService = orderService;
  }

  @GetMapping
  public List<Product> getAll(){
    return productRepo.findAll();
  }

  @GetMapping("/{id}")
  public Product getMethodName(@PathVariable Long id) {
      return productRepo.findById(id)
        .orElseThrow(()->new ResponseStatusException(
          HttpStatus.NOT_FOUND,"找不到分類"
        ));
  }
  
}
