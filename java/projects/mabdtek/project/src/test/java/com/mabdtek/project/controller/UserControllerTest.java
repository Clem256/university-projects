package com.mabdtek.project.controller;

import com.mabdtek.controller.UserController;
import com.mabdtek.entity.User;
import com.mabdtek.service.UserService;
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

class UserControllerTest {

    @Mock
    private UserService service;

    @InjectMocks
    private UserController controller;

    private User user1;
    private User user2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user1 = new User();
        user1.setId(1);
        user1.setEmail("test@example.com");

        user2 = new User();
        user2.setId(2);
        user2.setEmail("test2@example.com");
    }

    @Test
    void testGetAll() {
        when(service.getAll()).thenReturn(Arrays.asList(user1, user2));

        List<User> result = controller.getAll();

        assertEquals(2, result.size());
        verify(service, times(1)).getAll();
    }

    @Test
    void testGetByIdFound() {
        when(service.getById(1)).thenReturn(Optional.of(user1));

        ResponseEntity<User> response = controller.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(user1, response.getBody());
    }

    @Test
    void testGetByIdNotFound() {
        when(service.getById(999)).thenReturn(Optional.empty());

        ResponseEntity<User> response = controller.getById(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void testCreate() {
        when(service.create(user1)).thenReturn(user1);

        ResponseEntity<User> response = controller.create(user1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(user1, response.getBody());
        verify(service, times(1)).create(user1);
    }

    @Test
    void testUpdateFound() {
        when(service.update(1, user1)).thenReturn(Optional.of(user1));

        ResponseEntity<User> response = controller.update(1, user1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(user1, response.getBody());
    }

    @Test
    void testUpdateNotFound() {
        when(service.update(999, user1)).thenReturn(Optional.empty());

        ResponseEntity<User> response = controller.update(999, user1);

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
