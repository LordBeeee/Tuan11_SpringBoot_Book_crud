package com.example.tuan8_springboot_book_crud.Service;

import com.example.tuan8_springboot_book_crud.DTO.BookDto;
import com.example.tuan8_springboot_book_crud.Entity.Book;
import com.example.tuan8_springboot_book_crud.Repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@Service
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    public BookDto getById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow();

        return new BookDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.getPublisher(),
                book.getPublishedYear(),
                book.getQuantity(),
                book.getDescription(),
                book.getImageUrl(),
                book.getCreatedAt(),
                book.getUpdatedAt());
    }

    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    public Book create(BookDto req){
        Book book = new Book ();

        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setCategory(req.getCategory());
        book.setPublisher(req.getPublisher());
        book.setPublishedYear(req.getPublishedYear());
        book.setQuantity(req.getQuantity());
        book.setDescription(req.getDescription());
        book.setImageUrl(req.getImageUrl());

//        book.setCreatedAt(req.getCreatedAt());
//        book.setUpdatedAt(req.getUpdatedAt());

        return bookRepository.save(book);
    }

    public Book update(Long id, BookDto req) {
        Book book = bookRepository.findById(id).orElseThrow();

        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setCategory(req.getCategory());
        book.setPublisher(req.getPublisher());
        book.setPublishedYear(req.getPublishedYear());
        book.setQuantity(req.getQuantity());
        book.setDescription(req.getDescription());
        book.setImageUrl(req.getImageUrl());

//        book.setUpdatedAt(req.getUpdatedAt());

        return bookRepository.save(book);
    }
    public List<Book> search(String keyword) {
        return bookRepository
                .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrCategoryContainingIgnoreCase(
                        keyword, keyword, keyword
                );
    }
}
