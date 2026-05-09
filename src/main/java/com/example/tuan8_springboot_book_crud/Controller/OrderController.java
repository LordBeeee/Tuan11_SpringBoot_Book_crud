package com.example.tuan8_springboot_book_crud.Controller;

import com.example.tuan8_springboot_book_crud.DTO.CheckoutDto;
import com.example.tuan8_springboot_book_crud.Entity.Order;
import com.example.tuan8_springboot_book_crud.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/checkout")
    public Order checkout(@RequestBody CheckoutDto request, Principal principal) {
        return orderService.checkout(principal.getName(), request);
    }
}