package com.example.tuan8_springboot_book_crud.DTO;

import lombok.Data;

import java.util.List;

@Data
public class CheckoutDto {
    private List<CheckoutItemDto> items;
}