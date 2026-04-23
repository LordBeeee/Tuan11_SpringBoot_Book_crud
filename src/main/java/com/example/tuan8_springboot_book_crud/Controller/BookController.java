package com.example.tuan8_springboot_book_crud.Controller;

import com.example.tuan8_springboot_book_crud.DTO.BookDto;
import com.example.tuan8_springboot_book_crud.Entity.Book;
import com.example.tuan8_springboot_book_crud.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "http://localhost:5173")
public class BookController {
    @Autowired
    private BookService service;

    @GetMapping
    public List<Book> getAll() {
        return service.getAll();
    }

    @PostMapping(consumes = "application/json")
    public Book create(@RequestBody BookDto b) {
        return service.create(b);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody BookDto b) {
        return service.update(id, b);
    }
    @GetMapping("/{id}")
    public BookDto getById(@PathVariable Long id) {
        return service.getById(id);
    }
    @GetMapping("/search")
    public List<Book> findByTitle(@RequestParam String keyword){
        return service.search(keyword);
    }
}
