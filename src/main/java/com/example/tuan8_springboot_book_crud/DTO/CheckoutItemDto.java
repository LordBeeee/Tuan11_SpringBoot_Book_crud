package com.example.tuan8_springboot_book_crud.DTO;

import lombok.Data;

@Data
public class CheckoutItemDto {
    private Long bookId;
    private Integer quantity;
}