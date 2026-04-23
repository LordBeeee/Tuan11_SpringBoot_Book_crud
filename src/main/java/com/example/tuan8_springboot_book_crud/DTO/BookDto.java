package com.example.tuan8_springboot_book_crud.DTO;

import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.example.tuan8_springboot_book_crud.Entity.Book}
 */
@Value
public class BookDto implements Serializable {
    Long id;
    String title;
    String author;
    String category;
    String publisher;
    Integer publishedYear;
    Integer quantity;
    String description;
    String imageUrl;
    Instant createdAt;
    Instant updatedAt;
}