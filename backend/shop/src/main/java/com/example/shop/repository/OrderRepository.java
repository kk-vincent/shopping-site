package com.example.shop.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.shop.entity.Order;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long>{
  List<Order> findByMemberIdOrderByCreatedAtDesc(Long memberId);
}
