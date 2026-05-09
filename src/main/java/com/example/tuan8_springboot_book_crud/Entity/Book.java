package com.example.tuan8_springboot_book_crud.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "books", schema = "qlthuvien")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 150)
    private String author;

    @Column(nullable = false)
    private Double price;

    @Column
    private Integer quantity;

    @Column(name = "cover_image")
    private String coverImage;
}