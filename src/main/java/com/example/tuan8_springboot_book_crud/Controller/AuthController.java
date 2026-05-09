package com.example.tuan8_springboot_book_crud.Controller;

import com.example.tuan8_springboot_book_crud.DTO.RegisterDto;
import com.example.tuan8_springboot_book_crud.Entity.User;
import com.example.tuan8_springboot_book_crud.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public String register(@RequestBody RegisterDto request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            return "Username đã tồn tại";
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");

        userRepository.save(user);

        return "Đăng ký thành công";
    }
}