package com.mabdtek.project.controller;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.mabdtek.controller.ComicsContributorRoleController;
import com.mabdtek.entity.ComicsContributorRole;
import com.mabdtek.service.ComicsContributorRoleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ComicsContributorRoleControllerTest {

    @Mock
    private ComicsContributorRoleService service;

    @InjectMocks
    private ComicsContributorRoleController controller;

    private ComicsContributorRole ccr1;
    private ComicsContributorRole ccr2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        ccr1 = new ComicsContributorRole();
        ccr1.setId(1);

        ccr2 = new ComicsContributorRole();
        ccr2.setId(2);
    }

    @Test
    void testGetAll() {
        when(service.getAll()).thenReturn(Arrays.asList(ccr1, ccr2));

        List<ComicsContributorRole> result = controller.getAll();

        assertEquals(2, result.size());
        verify(service).getAll();
    }

    @Test
    void testGetByIdFound() {
        when(service.getById(1)).thenReturn(Optional.of(ccr1));

        ResponseEntity<ComicsContributorRole> response = controller.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(ccr1, response.getBody());
        verify(service).getById(1);
    }

    @Test
    void testGetByIdNotFound() {
        when(service.getById(99)).thenReturn(Optional.empty());

        ResponseEntity<ComicsContributorRole> response = controller.getById(99);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service).getById(99);
    }

    @Test
    void testGetByComicsFound() {
        when(service.getByComicsEan("9781234567897")).thenReturn(Arrays.asList(ccr1, ccr2));

        ResponseEntity<List<ComicsContributorRole>> response = controller.getByComics("9781234567897");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        verify(service).getByComicsEan("9781234567897");
    }

    @Test
    void testGetByComicsNotFound() {
        when(service.getByComicsEan("9999999999999")).thenReturn(List.of());

        ResponseEntity<List<ComicsContributorRole>> response = controller.getByComics("9999999999999");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service).getByComicsEan("9999999999999");
    }

    @Test
    void testGetByContributorRoleFound() {
        when(service.getByContributorRoleId(1)).thenReturn(Arrays.asList(ccr1, ccr2));

        ResponseEntity<List<ComicsContributorRole>> response = controller.getByContributorRole(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        verify(service).getByContributorRoleId(1);
    }

    @Test
    void testGetByContributorRoleNotFound() {
        when(service.getByContributorRoleId(99)).thenReturn(List.of());

        ResponseEntity<List<ComicsContributorRole>> response = controller.getByContributorRole(99);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service).getByContributorRoleId(99);
    }

    @Test
    void testGetByComicsAndContributorRoleFound() {
        when(service.getByComicsEanAndContributorRoleId("9781234567897", 2)).thenReturn(Optional.of(ccr1));

        ResponseEntity<ComicsContributorRole> response = controller.getByComicsAndContributorRole("9781234567897", 2);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(ccr1, response.getBody());
        verify(service).getByComicsEanAndContributorRoleId("9781234567897", 2);
    }

    @Test
    void testGetByComicsAndContributorRoleNotFound() {
        when(service.getByComicsEanAndContributorRoleId("9781234567897", 2)).thenReturn(Optional.empty());

        ResponseEntity<ComicsContributorRole> response = controller.getByComicsAndContributorRole("9781234567897", 2);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service).getByComicsEanAndContributorRoleId("9781234567897", 2);
    }

    @Test
    void testCreate() {
        when(service.create(ccr1)).thenReturn(ccr1);

        ResponseEntity<ComicsContributorRole> response = controller.create(ccr1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(ccr1, response.getBody());
        verify(service).create(ccr1);
    }

    @Test
    void testUpdateFound() {
        when(service.update(1, ccr1)).thenReturn(Optional.of(ccr1));

        ResponseEntity<ComicsContributorRole> response = controller.update(1, ccr1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(ccr1, response.getBody());
        verify(service).update(1, ccr1);
    }

    @Test
    void testUpdateNotFound() {
        when(service.update(99, ccr1)).thenReturn(Optional.empty());

        ResponseEntity<ComicsContributorRole> response = controller.update(99, ccr1);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service).update(99, ccr1);
    }

    @Test
    void testDelete() {
        doNothing().when(service).delete(1);

        ResponseEntity<Void> response = controller.delete(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service).delete(1);
    }
}
