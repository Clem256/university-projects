package com.mabdtek.project.controller;

import com.mabdtek.controller.ComicsController;
import com.mabdtek.entity.Comics;
import com.mabdtek.service.ComicsService;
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

class ComicsControllerTest {

    @Mock
    private ComicsService service;

    @InjectMocks
    private ComicsController controller;

    private Comics comic1;
    private Comics comic2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        comic1 = new Comics();
        comic1.setEan("123");
        comic1.setAlbumTitle("Lucky");

        comic2 = new Comics();
        comic2.setEan("456");
        comic2.setAlbumTitle("Luke");
    }

    @Test
    void testGetAll() {
        when(service.getAll()).thenReturn(Arrays.asList(comic1, comic2));

        List<Comics> result = controller.getAll();

        assertEquals(2, result.size());
        verify(service, times(1)).getAll();
    }

    @Test
    void testGetByIdFound() {
        when(service.getById("123")).thenReturn(Optional.of(comic1));

        ResponseEntity<Comics> response = controller.getById("123");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(comic1, response.getBody());
    }

    @Test
    void testGetByIdNotFound() {
        when(service.getById("999")).thenReturn(Optional.empty());

        ResponseEntity<Comics> response = controller.getById("999");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void testCreate() {
        when(service.create(comic1)).thenReturn(comic1);

        ResponseEntity<Comics> response = controller.create(comic1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(comic1, response.getBody());
        verify(service, times(1)).create(comic1);
    }

    @Test
    void testUpdateFound() {
        when(service.update("123", comic1)).thenReturn(Optional.of(comic1));

        ResponseEntity<Comics> response = controller.update("123", comic1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(comic1, response.getBody());
    }

    @Test
    void testUpdateNotFound() {
        when(service.update("999", comic1)).thenReturn(Optional.empty());

        ResponseEntity<Comics> response = controller.update("999", comic1);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testDelete() {
        doNothing().when(service).delete("123");

        ResponseEntity<Void> response = controller.delete("123");

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service, times(1)).delete("123");
    }
}
