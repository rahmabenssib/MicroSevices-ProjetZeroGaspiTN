package com.example.notificationservice.Controllers;

import com.example.notificationservice.models.User;
import com.example.notificationservice.Repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository repo;

    // Create a local copy of the user
    @PostMapping
    public ResponseEntity<User> create(@RequestBody User incoming) {
        return ResponseEntity.ok(repo.save(incoming));
    }

    // Read a user
    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id) {
        return ResponseEntity.ok(repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found")));
    }

    // List all users
    @GetMapping
    public ResponseEntity<List<User>> findAll() {
        return ResponseEntity.ok(repo.findAll());
    }
}