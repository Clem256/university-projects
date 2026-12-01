package com.mabdtek.project.controller;

import com.mabdtek.controller.CommentController;
import com.mabdtek.entity.Comment;
import com.mabdtek.service.CommentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CommentControllerTest {

    @Mock
    private CommentService service;

    @InjectMocks
    private CommentController controller;

    private Comment comment1;
    private Comment comment2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        comment1 = new Comment();
        comment1.setId(1);
        comment1.setContent("First comment");

        comment2 = new Comment();
        comment2.setId(2);
        comment2.setContent("Second comment");
    }

    @Test
    void testGetAll() {
        when(service.getAll()).thenReturn(Arrays.asList(comment1, comment2));

        List<Comment> result = controller.getAll();

        assertEquals(2, result.size());
        verify(service, times(1)).getAll();
    }

    @Test
    void testGetByIdFound() {
        when(service.getById(1)).thenReturn(Optional.of(comment1));

        ResponseEntity<Comment> response = controller.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(comment1, response.getBody());
    }

    @Test
    void testGetByIdNotFound() {
        when(service.getById(999)).thenReturn(Optional.empty());

        ResponseEntity<Comment> response = controller.getById(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void testCreate() {
        when(service.create(comment1)).thenReturn(comment1);

        ResponseEntity<Comment> response = controller.create(comment1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(comment1, response.getBody());
        verify(service, times(1)).create(comment1);
    }

    @Test
    void testUpdateFound() {
        when(service.update(1, comment1)).thenReturn(Optional.of(comment1));

        ResponseEntity<Comment> response = controller.update(1, comment1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(comment1, response.getBody());
    }

    @Test
    void testUpdateNotFound() {
        when(service.update(999, comment1)).thenReturn(Optional.empty());

        ResponseEntity<Comment> response = controller.update(999, comment1);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testDelete() {
        doNothing().when(service).delete(1);

        ResponseEntity<Void> response = controller.delete(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service, times(1)).delete(1);
    }
}
