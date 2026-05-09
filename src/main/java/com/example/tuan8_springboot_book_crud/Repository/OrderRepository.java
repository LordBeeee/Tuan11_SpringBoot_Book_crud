package com.example.tuan8_springboot_book_crud.Repository;

import com.example.tuan8_springboot_book_crud.Entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
