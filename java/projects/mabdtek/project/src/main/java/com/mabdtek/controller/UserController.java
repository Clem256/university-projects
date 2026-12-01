package com.mabdtek.controller;

import com.mabdtek.entity.User;
import com.mabdtek.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "API for managing users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all users")
    public List<User> getAll() {
        log.info("Request : get all users");
        List<User> users = service.getAll();
        log.debug("Users : {}", users);
        return users;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a user by ID")
    @ApiResponse(responseCode = "200", description = "User found")
    @ApiResponse(responseCode = "404", description = "User not found")
    public ResponseEntity<User> getById(@PathVariable Integer id) {
        log.info("Request: get user with id {}", id);
        return service.getById(id)
                .map(user -> {
                    log.info("User {} found", id);
                    return ResponseEntity.ok(user);
                })
                .orElseGet(() -> {
                    log.warn("User {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Operation(summary = "Create a new user")
    @ApiResponse(responseCode = "201", description = "User created")
    public ResponseEntity<User> create(@RequestBody User user) {
        log.info("Request: create user");
        log.debug("Value: {}", user);

        User savedUser = service.create(user);
        log.info("User created with id {}", savedUser.getId());

        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing user")
    @ApiResponse(responseCode = "200", description = "User updated")
    @ApiResponse(responseCode = "404", description = "User not found")
    public ResponseEntity<User> update(@PathVariable Integer id, @RequestBody User user) {
        log.info("Request: update user {}", id);
        return service.update(id, user)
                .map(updated -> {
                    log.info("User {} updated", id);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    log.warn("Cannot update: user {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a user")
    @ApiResponse(responseCode = "204", description = "User deleted")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        log.info("Request: delete user {}", id);
        service.delete(id);
        log.info("User {} deleted", id);
        return ResponseEntity.noContent().build();
    }
}
