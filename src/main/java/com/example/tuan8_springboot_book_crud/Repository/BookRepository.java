package com.example.tuan8_springboot_book_crud.Repository;

import com.example.tuan8_springboot_book_crud.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//public interface BookRepository extends JpaRepository<Book, Long> {
//    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrCategoryContainingIgnoreCase(
//            String title, String author, String category
//    );
//}
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingIgnoreCase(String keyword);
}