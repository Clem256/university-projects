package com.mabdtek.project.controller;

import com.mabdtek.controller.TriviaController;
import com.mabdtek.entity.Trivia;
import com.mabdtek.service.TriviaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TriviaControllerTest {

    @Mock
    private TriviaService service;

    @InjectMocks
    private TriviaController controller;

    private Trivia trivia1;
    private Trivia trivia2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        trivia1 = new Trivia();
        trivia1.setId(1);
        trivia1.setTriviaText("Trivia 1");

        trivia2 = new Trivia();
        trivia2.setId(2);
        trivia2.setTriviaText("Trivia 2");
    }

    @Test
    void testGetAll() {
        when(service.getAll()).thenReturn(Arrays.asList(trivia1, trivia2));

        List<Trivia> result = controller.getAll();

        assertEquals(2, result.size());
        verify(service, times(1)).getAll();
    }

    @Test
    void testGetByIdFound() {
        when(service.getById(1)).thenReturn(Optional.of(trivia1));

        ResponseEntity<Trivia> response = controller.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(trivia1, response.getBody());
    }

    @Test
    void testGetByIdNotFound() {
        when(service.getById(999)).thenReturn(Optional.empty());

        ResponseEntity<Trivia> response = controller.getById(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void testGetByComicsFound() {
        when(service.getTriviasByComicEan("12345")).thenReturn(Arrays.asList(trivia1, trivia2));

        ResponseEntity<List<Trivia>> response = controller.getByComics("12345");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
    }

    @Test
    void testGetByComicsNotFound() {
        when(service.getTriviasByComicEan("99999")).thenReturn(Collections.emptyList());

        ResponseEntity<List<Trivia>> response = controller.getByComics("99999");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testCreate() {
        when(service.create(trivia1)).thenReturn(trivia1);

        ResponseEntity<Trivia> response = controller.create(trivia1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(trivia1, response.getBody());
        verify(service, times(1)).create(trivia1);
    }

    @Test
    void testUpdateFound() {
        when(service.update(1, trivia1)).thenReturn(Optional.of(trivia1));

        ResponseEntity<Trivia> response = controller.update(1, trivia1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(trivia1, response.getBody());
    }

    @Test
    void testUpdateNotFound() {
        when(service.update(999, trivia1)).thenReturn(Optional.empty());

        ResponseEntity<Trivia> response = controller.update(999, trivia1);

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
