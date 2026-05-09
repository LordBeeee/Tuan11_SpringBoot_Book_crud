package com.example.tuan8_springboot_book_crud.Service;

import com.example.tuan8_springboot_book_crud.DTO.BookDto;
import com.example.tuan8_springboot_book_crud.Entity.Book;
import com.example.tuan8_springboot_book_crud.Repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
                book.getPrice(),
                book.getQuantity(),
                book.getCoverImage()
        );
    }

    public Book create(BookDto req) {
        Book book = new Book();

        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setPrice(req.getPrice());
        book.setQuantity(req.getQuantity());
        book.setCoverImage(req.getCoverImage());

        return bookRepository.save(book);
    }

    public Book update(Long id, BookDto req) {
        Book book = bookRepository.findById(id).orElseThrow();

        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setPrice(req.getPrice());
        book.setQuantity(req.getQuantity());
        book.setCoverImage(req.getCoverImage());

        return bookRepository.save(book);
    }

    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    public List<Book> search(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword);
    }
}