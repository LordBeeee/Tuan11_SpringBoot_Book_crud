package com.example.tuan8_springboot_book_crud.Service;

import com.example.tuan8_springboot_book_crud.DTO.CheckoutDto;
import com.example.tuan8_springboot_book_crud.DTO.CheckoutItemDto;
import com.example.tuan8_springboot_book_crud.Entity.Book;
import com.example.tuan8_springboot_book_crud.Entity.Order;
import com.example.tuan8_springboot_book_crud.Entity.OrderItem;
import com.example.tuan8_springboot_book_crud.Entity.User;
import com.example.tuan8_springboot_book_crud.Repository.BookRepository;
import com.example.tuan8_springboot_book_crud.Repository.OrderRepository;
import com.example.tuan8_springboot_book_crud.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public Order checkout(String username, CheckoutDto request) {
        User user = userRepository.findByUsername(username).orElseThrow();

        Order order = new Order();
        order.setUser(user);
        order.setStatus("PAID");

        double total = 0;

        for (CheckoutItemDto itemDto : request.getItems()) {
            Book book = bookRepository.findById(itemDto.getBookId()).orElseThrow();

            if (book.getQuantity() < itemDto.getQuantity()) {
                throw new RuntimeException("Sách không đủ số lượng: " + book.getTitle());
            }

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setBook(book);
            item.setQuantity(itemDto.getQuantity());
            item.setPrice(book.getPrice());

            order.getItems().add(item);

            total += book.getPrice() * itemDto.getQuantity();

            book.setQuantity(book.getQuantity() - itemDto.getQuantity());
            bookRepository.save(book);
        }

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }
}