package com.example.tuan8_springboot_book_crud.DTO;

import jakarta.validation.constraints.*;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.example.tuan8_springboot_book_crud.Entity.Book}
 */
@Value
public class BookDto implements Serializable {
    Long id;

    @NotBlank(message = "Tên sách không được rỗng")
    String title;

    @NotBlank(message = "Tác giả không được rỗng")
    String author;
    String category;
    String publisher;

    @Min(value = 1000, message = "Năm xuất bản không hợp lệ")
    @Max(value = 2026, message = "Năm xuất bản không được lớn hơn năm hiện tại")
    Integer publishedYear;

    @Min(value = 0, message = "Số lượng không được âm")
    Integer quantity;
    String description;
    String imageUrl;
    Instant createdAt;
    Instant updatedAt;
}