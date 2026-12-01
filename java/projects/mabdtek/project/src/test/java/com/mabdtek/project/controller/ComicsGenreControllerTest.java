package com.mabdtek.project.controller;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.mabdtek.controller.ComicsGenreController;
import com.mabdtek.entity.ComicsGenre;
import com.mabdtek.service.ComicsGenreService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ComicsGenreControllerTest {

    @Mock
    private ComicsGenreService service;

    @InjectMocks
    private ComicsGenreController controller;

    private ComicsGenre cg1;
    private ComicsGenre cg2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        cg1 = new ComicsGenre();
        cg1.setId(1);

        cg2 = new ComicsGenre();
        cg2.setId(2);
    }

    @Test
    void testGetAll() {
        when(service.getAll()).thenReturn(Arrays.asList(cg1, cg2));

        List<ComicsGenre> result = controller.getAll();

        assertEquals(2, result.size());
        verify(service).getAll();
    }

    @Test
    void testGetByIdFound() {
        when(service.getById(1)).thenReturn(Optional.of(cg1));

        ResponseEntity<ComicsGenre> response = controller.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(cg1, response.getBody());
        verify(service).getById(1);
    }

    @Test
    void testGetByIdNotFound() {
        when(service.getById(999)).thenReturn(Optional.empty());

        ResponseEntity<ComicsGenre> response = controller.getById(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service).getById(999);
    }

    @Test
    void testGetByComicsFound() {
        when(service.getByComicsId("1")).thenReturn(Arrays.asList(cg1, cg2));

        ResponseEntity<List<ComicsGenre>> response = controller.getByComics("1");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        verify(service).getByComicsId("1");
    }

    @Test
    void testGetByComicsNotFound() {
        when(service.getByComicsId("99")).thenReturn(List.of());

        ResponseEntity<List<ComicsGenre>> response = controller.getByComics("99");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service).getByComicsId("99");
    }

    @Test
    void testGetByGenreFound() {
        when(service.getByGenreId(1)).thenReturn(Arrays.asList(cg1, cg2));

        ResponseEntity<List<ComicsGenre>> response = controller.getByGenre(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        verify(service).getByGenreId(1);
    }

    @Test
    void testGetByGenreNotFound() {
        when(service.getByGenreId(99)).thenReturn(List.of());

        ResponseEntity<List<ComicsGenre>> response = controller.getByGenre(99);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service).getByGenreId(99);
    }

    @Test
    void testGetByComicsAndGenreFound() {
        when(service.getByComicsIdAndGenreId("1", 2)).thenReturn(Optional.of(cg1));

        ResponseEntity<ComicsGenre> response = controller.getByComicsAndGenre("1", 2);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(cg1, response.getBody());
        verify(service).getByComicsIdAndGenreId("1", 2);
    }

    @Test
    void testGetByComicsAndGenreNotFound() {
        when(service.getByComicsIdAndGenreId("1", 2)).thenReturn(Optional.empty());

        ResponseEntity<ComicsGenre> response = controller.getByComicsAndGenre("1", 2);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service).getByComicsIdAndGenreId("1", 2);
    }

    @Test
    void testCreate() {
        when(service.create(cg1)).thenReturn(cg1);

        ResponseEntity<ComicsGenre> response = controller.create(cg1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(cg1, response.getBody());
        verify(service).create(cg1);
    }

    @Test
    void testUpdateFound() {
        when(service.update(1, cg1)).thenReturn(Optional.of(cg1));

        ResponseEntity<ComicsGenre> response = controller.update(1, cg1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(cg1, response.getBody());
        verify(service).update(1, cg1);
    }

    @Test
    void testUpdateNotFound() {
        when(service.update(99, cg1)).thenReturn(Optional.empty());

        ResponseEntity<ComicsGenre> response = controller.update(99, cg1);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service).update(99, cg1);
    }

    @Test
    void testDelete() {
        doNothing().when(service).delete(1);

        ResponseEntity<Void> response = controller.delete(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service).delete(1);
    }
}
