package com.ra.Phan_Quyen_Security.controller;

import com.ra.Phan_Quyen_Security.model.User;
import com.ra.Phan_Quyen_Security.repo.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
    }

    @GetMapping("/categories")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public String getCategories() {
        return "Danh sách danh mục";
    }
}
