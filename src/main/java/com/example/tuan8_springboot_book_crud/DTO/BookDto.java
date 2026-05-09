package com.example.tuan8_springboot_book_crud.DTO;

import jakarta.validation.constraints.*;
import lombok.Value;

import java.io.Serializable;

@Value
public class BookDto implements Serializable {
    Long id;

    @NotBlank(message = "Tên sách không được rỗng")
    String title;

    @NotBlank(message = "Tác giả không được rỗng")
    String author;

    @NotNull(message = "Giá sách không được rỗng")
    @Min(value = 0, message = "Giá sách không được âm")
    Double price;

    @Min(value = 0, message = "Số lượng không được âm")
    Integer quantity;

    String coverImage;
}