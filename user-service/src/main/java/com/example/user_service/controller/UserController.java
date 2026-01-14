package com.example.user_service.controller;

import com.example.user_service.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping("/getAll")
    public List<User> getUsers() {
        return getAllUsers();
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Order Service is healthy");
    }

    //Create list of users and return
    private List<User> getAllUsers() {
        return List.of(
                new User(1, "Ram", "ram@abc.com"),
                new User(2, "Shyam", "shyam@abc.com"),
                new User(3, "Mohan", "mohan@abc,com")
        );
    }
}
