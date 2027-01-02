package com.example.shop.service;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.shop.dto.OrderDto;
import com.example.shop.dto.OrderItemDto;
import com.example.shop.entity.Member;
import com.example.shop.entity.Order;
import com.example.shop.entity.OrderItem;
import com.example.shop.entity.Product;
import com.example.shop.repository.MemberRepository;
import com.example.shop.repository.OrderItemRepository;
import com.example.shop.repository.OrderRepository;
import com.example.shop.repository.ProductRepository;
import com.example.shop.dto.OrderResponse;

import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;
import com.example.shop.dto.OrderDetailResponse;
import com.example.shop.dto.OrderItemResponse;


@Service
public class OrderService {
  private final OrderRepository orderRepo;
  private final OrderItemRepository orderItemRepo;
  private final ProductRepository productRepo;
  private final MemberRepository memberRepo;

  public OrderService(OrderRepository orderRepo,OrderItemRepository orderItemRepo,ProductRepository productRepo,MemberRepository memberRepo){
    this.orderRepo=orderRepo;
    this.orderItemRepo=orderItemRepo;
    this.productRepo=productRepo;
    this.memberRepo=memberRepo;
  }

  @Transactional
  public Order createOrder(OrderDto dto){

    Member member=memberRepo.findById(dto.memberId())
      .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"找不到會員"));

    if(dto.items()==null || dto.items().isEmpty()){
      throw new IllegalArgumentException("購物車不可為空");
    }
      
    Order order=new Order();
    order.setMember(member);
    order.setStatus("CREATED");
    order.setTotalAmount(0);
    order.setCreatedAt(LocalDateTime.now());
    orderRepo.save(order);

    int total=0;

    for(OrderItemDto item:dto.items()){
      if(item.quantity()<1){
        throw new IllegalArgumentException("數量必須大於0");
      }

      Product product=productRepo.findById(item.productId())
        .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"找不到商品"));
      
      if(product.getStock()<item.quantity()){
        throw new IllegalStateException("庫存不足");
      }

      product.setStock(product.getStock()-item.quantity());
      OrderItem orderItem=new OrderItem();
      orderItem.setOrder(order);
      orderItem.setProduct(product);
      orderItem.setQuantity(item.quantity());
      orderItem.setUnitPrice(product.getPrice());
      
      total+=item.quantity()*product.getPrice();
      orderItemRepo.save(orderItem);
    }
    order.setTotalAmount(total);

    return order;
  }

  public List<OrderResponse> getOrders(Long memberId){
    List<OrderResponse> result=new ArrayList<>();

    for(Order order:orderRepo.findByMemberIdOrderByCreatedAtDesc(memberId)){
      result.add(new OrderResponse(
        order.getId(),
        order.getTotalAmount(),
        order.getStatus(),
        order.getCreatedAt()
      ));
    }
    return result;
  }

  @Transactional
  public OrderDetailResponse getOrderDetail(Long id){
    Order order=orderRepo.findById(id)
      .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"找不到訂單"));

    List<OrderItemResponse> items=new ArrayList<>();
    for(OrderItem item:orderItemRepo.findByOrderId(id)){
      items.add(new OrderItemResponse(
        item.getProduct().getName(),
        item.getUnitPrice(),
        item.getQuantity()
      ));
    }

    return new OrderDetailResponse(order.getId(),order.getTotalAmount(),order.getStatus(),order.getCreatedAt(),items);
  }

  @Transactional
  public void cancelOrder(Long id){
    Order order=orderRepo.findById(id)
      .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"找不到訂單"));

    if(!"CREATED".equals(order.getStatus())){
      throw new IllegalStateException("此訂單無法取消");
    }

    for(OrderItem item:orderItemRepo.findByOrderId(id)){
      Product product=item.getProduct();
      product.setStock(product.getStock()+item.getQuantity());
    }
    order.setStatus("CANCELLED");
  }
}
