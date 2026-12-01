package com.mabdtek.controller;

import com.mabdtek.entity.Comment;
import com.mabdtek.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@Tag(name = "Comments", description = "API for managing comments")
public class CommentController {
    private static final Logger log = LoggerFactory.getLogger(CommentController.class);
    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all comments")
    public List<Comment> getAll() {
        log.info("Request: get all comments");
        List<Comment> comments = service.getAll();
        log.debug("Comments retrieved: {}", comments);
        return comments;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a comment by ID")
    @ApiResponse(responseCode = "200", description = "Comment found")
    @ApiResponse(responseCode = "404", description = "Comment not found")
    public ResponseEntity<Comment> getById(@PathVariable Integer id) {
        log.info("Request: get comment with id {}", id);

        return service.getById(id)
                .map(comment -> {
                    log.info("Comment {} found", id);
                    return ResponseEntity.ok(comment);
                })
                .orElseGet(() -> {
                    log.warn("Comment {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Operation(summary = "Create a new comment")
    @ApiResponse(responseCode = "201", description = "Comment created")
    public ResponseEntity<Comment> create(@RequestBody Comment comment) {
        log.info("Request: create comment");
        log.debug("Value: {}", comment);
        Comment savedComment = service.create(comment);
        log.info("Comment created with id {}", savedComment.getId());
        return new ResponseEntity<>(savedComment, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing comment")
    @ApiResponse(responseCode = "200", description = "Comment updated")
    @ApiResponse(responseCode = "404", description = "Comment not found")
    public ResponseEntity<Comment> update(@PathVariable Integer id, @RequestBody Comment comment) {
        log.info("Request: update comment {}", id);
        log.debug("Value: {}", comment);

        return service.update(id, comment)
                .map(updated -> {
                    log.info("Comment {} updated", id);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    log.warn("Cannot update: comment {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a comment")
    @ApiResponse(responseCode = "204", description = "Comment deleted")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        log.info("Request: delete comment {}", id);
        service.delete(id);
        log.info("Comment {} deleted", id);
        return ResponseEntity.noContent().build();
    }
}
