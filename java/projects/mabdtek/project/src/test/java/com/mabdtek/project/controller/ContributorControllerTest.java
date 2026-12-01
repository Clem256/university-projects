package com.mabdtek.project.controller;

import com.mabdtek.controller.ContributorController;
import com.mabdtek.entity.Contributor;
import com.mabdtek.service.ContributorService;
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

class ContributorControllerTest {

    @Mock
    private ContributorService service;

    @InjectMocks
    private ContributorController controller;

    private Contributor contributor1;
    private Contributor contributor2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        contributor1 = new Contributor();
        contributor1.setId(1);
        contributor1.setName("Lucky Luke");

        contributor2 = new Contributor();
        contributor2.setId(2);
        contributor2.setName("Dupont Dupont");
    }

    @Test
    void testGetAll() {
        when(service.getAll()).thenReturn(Arrays.asList(contributor1, contributor2));

        List<Contributor> result = controller.getAll();

        assertEquals(2, result.size());
        verify(service, times(1)).getAll();
    }

    @Test
    void testGetByIdFound() {
        when(service.getById(1)).thenReturn(Optional.of(contributor1));

        ResponseEntity<Contributor> response = controller.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(contributor1, response.getBody());
    }

    @Test
    void testGetByIdNotFound() {
        when(service.getById(999)).thenReturn(Optional.empty());

        ResponseEntity<Contributor> response = controller.getById(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void testCreate() {
        when(service.create(contributor1)).thenReturn(contributor1);

        ResponseEntity<Contributor> response = controller.create(contributor1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(contributor1, response.getBody());
        verify(service, times(1)).create(contributor1);
    }

    @Test
    void testUpdateFound() {
        when(service.update(1, contributor1)).thenReturn(Optional.of(contributor1));

        ResponseEntity<Contributor> response = controller.update(1, contributor1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(contributor1, response.getBody());
    }

    @Test
    void testUpdateNotFound() {
        when(service.update(999, contributor1)).thenReturn(Optional.empty());

        ResponseEntity<Contributor> response = controller.update(999, contributor1);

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
