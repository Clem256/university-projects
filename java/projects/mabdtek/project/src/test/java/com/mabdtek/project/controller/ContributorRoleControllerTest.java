package com.mabdtek.project.controller;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.mabdtek.controller.ContributorRoleController;
import com.mabdtek.entity.Contributor;
import com.mabdtek.entity.ContributorRole;
import com.mabdtek.service.ContributorRoleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ContributorRoleControllerTest {

    @Mock
    private ContributorRoleService service;

    @InjectMocks
    private ContributorRoleController controller;

    private ContributorRole cr1;
    private ContributorRole cr2;
    private Contributor contributor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        contributor = new Contributor();
        contributor.setId(1);
        contributor.setName("Jane Doe");

        cr1 = new ContributorRole();
        cr1.setId(1);
        cr1.setContributor(contributor);
        cr1.setRole("Writer");

        cr2 = new ContributorRole();
        cr2.setId(2);
        cr2.setContributor(contributor);
        cr2.setRole("Artist");
    }

    @Test
    void testGetAll() {
        when(service.getAll()).thenReturn(Arrays.asList(cr1, cr2));

        List<ContributorRole> result = controller.getAll();

        assertEquals(2, result.size());
        verify(service, times(1)).getAll();
    }

    @Test
    void testGetByIdFound() {
        when(service.getById(1)).thenReturn(Optional.of(cr1));

        ResponseEntity<ContributorRole> response = controller.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(cr1, response.getBody());
        verify(service, times(1)).getById(1);
    }

    @Test
    void testGetByIdNotFound() {
        when(service.getById(999)).thenReturn(Optional.empty());

        ResponseEntity<ContributorRole> response = controller.getById(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service, times(1)).getById(999);
    }

    @Test
    void testCreate() {
        when(service.create(cr1)).thenReturn(cr1);

        ResponseEntity<ContributorRole> response = controller.create(cr1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(cr1, response.getBody());
        verify(service, times(1)).create(cr1);
    }

    @Test
    void testUpdateFound() {
        when(service.update(1, cr1)).thenReturn(Optional.of(cr1));

        ResponseEntity<ContributorRole> response = controller.update(1, cr1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(cr1, response.getBody());
        verify(service, times(1)).update(1, cr1);
    }

    @Test
    void testUpdateNotFound() {
        when(service.update(999, cr1)).thenReturn(Optional.empty());

        ResponseEntity<ContributorRole> response = controller.update(999, cr1);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service, times(1)).update(999, cr1);
    }

    @Test
    void testDelete() {
        doNothing().when(service).delete(1);

        ResponseEntity<Void> response = controller.delete(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service, times(1)).delete(1);
    }
}
