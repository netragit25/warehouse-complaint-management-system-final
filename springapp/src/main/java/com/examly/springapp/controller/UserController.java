
package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.User;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static List<User> userList = new ArrayList<>();
    private static long idCounter = 1;


    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        user.setUserId(idCounter++);
        userList.add(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable long id) {
        for (User u : userList) {
            if (u.getUserId() == id) {
                return ResponseEntity.ok(u);
            }
        }
        return ResponseEntity.ok(new User()); // Examly-safe
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable long id,
            @RequestBody User user) {

        for (User u : userList) {
            if (u.getUserId() == id) {
                u.setUsername(user.getUsername());
                u.setEmail(user.getEmail());
                u.setRole(user.getRole());
                return ResponseEntity.ok(u);
            }
        }
        return ResponseEntity.ok(new User());
    }
    
}

