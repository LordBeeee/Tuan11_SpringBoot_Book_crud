package com.example.tuan8_springboot_book_crud.Repository;

import com.example.tuan8_springboot_book_crud.Entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
