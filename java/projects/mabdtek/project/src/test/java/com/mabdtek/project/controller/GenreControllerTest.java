package com.mabdtek.project.controller;

import com.mabdtek.controller.GenreController;
import com.mabdtek.entity.Genre;
import com.mabdtek.service.GenreService;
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

class GenreControllerTest {

    @Mock
    private GenreService service;

    @InjectMocks
    private GenreController controller;

    private Genre genre1;
    private Genre genre2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        genre1 = new Genre();
        genre1.setId(1);
        genre1.setGenreName("Action");

        genre2 = new Genre();
        genre2.setId(2);
        genre2.setGenreName("Fantasy");
    }

    @Test
    void testGetAll() {
        when(service.getAll()).thenReturn(Arrays.asList(genre1, genre2));

        List<Genre> result = controller.getAll();

        assertEquals(2, result.size());
        verify(service, times(1)).getAll();
    }

    @Test
    void testGetByIdFound() {
        when(service.getById(1)).thenReturn(Optional.of(genre1));

        ResponseEntity<Genre> response = controller.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(genre1, response.getBody());
    }

    @Test
    void testGetByIdNotFound() {
        when(service.getById(999)).thenReturn(Optional.empty());

        ResponseEntity<Genre> response = controller.getById(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void testGetGenresByComicsFound() {
        when(service.getGenresByComicEan("12345")).thenReturn(Arrays.asList(genre1, genre2));

        ResponseEntity<List<Genre>> response = controller.getGenresByComics("12345");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
    }

    @Test
    void testGetGenresByComicsNotFound() {
        when(service.getGenresByComicEan("99999")).thenReturn(Collections.emptyList());

        ResponseEntity<List<Genre>> response = controller.getGenresByComics("99999");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testCreate() {
        when(service.create(genre1)).thenReturn(genre1);

        ResponseEntity<Genre> response = controller.create(genre1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(genre1, response.getBody());
        verify(service, times(1)).create(genre1);
    }

    @Test
    void testUpdateFound() {
        when(service.update(1, genre1)).thenReturn(Optional.of(genre1));

        ResponseEntity<Genre> response = controller.update(1, genre1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(genre1, response.getBody());
    }

    @Test
    void testUpdateNotFound() {
        when(service.update(999, genre1)).thenReturn(Optional.empty());

        ResponseEntity<Genre> response = controller.update(999, genre1);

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
