package com.example.yurii_yakunenkov.old;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final List<User> users = new ArrayList<>();

    @PostMapping
    public ResponseEntity<Void> addUser(@RequestBody User user) {
        users.add(user);
        return ResponseEntity.accepted().build();
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deleteUser(@PathVariable int index) {
        users.remove(index);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{index}")
    public ResponseEntity<User> getUser(@PathVariable int index) {
        return ResponseEntity.ok(users.get(index));
    }

    @GetMapping
    public ResponseEntity<List<User>> getUsers() {
        return ResponseEntity.ok(users);
    }

    @PutMapping("/{index}")
    public ResponseEntity<Void> updateAge(
            @PathVariable int index,
            @RequestBody Integer newAge) {

        users.get(index).setAge(newAge);
        return ResponseEntity.accepted().build();
    }
}