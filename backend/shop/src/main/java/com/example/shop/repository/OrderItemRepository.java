package com.example.shop.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.shop.entity.OrderItem;
import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long>{
  List<OrderItem> findByOrderId(Long orderId);
}
