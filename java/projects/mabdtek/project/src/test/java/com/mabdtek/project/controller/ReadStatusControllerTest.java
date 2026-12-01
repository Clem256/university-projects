package com.mabdtek.project.controller;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.mabdtek.controller.ReadStatusController;
import com.mabdtek.entity.Comics;
import com.mabdtek.entity.ReadStatus;
import com.mabdtek.entity.User;
import com.mabdtek.service.ReadStatusService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ReadStatusControllerTest {

    @Mock
    private ReadStatusService service;

    @InjectMocks
    private ReadStatusController controller;

    private ReadStatus rs1;
    private ReadStatus rs2;

    private User user;
    private Comics comics;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setId(1);
        user.setUsername("jdoe");
        user.setPassword("secret"); // dans les tests unitaires c'est ok
        user.setEmail("jdoe@example.com");

        comics = new Comics();
        comics.setEan("9781234567897");
        comics.setSeriesTitle("Super Series");
        comics.setAlbumTitle("Volume 1");
        comics.setTome("T01");
        comics.setPublicationDate(LocalDate.of(2020, 5, 20));
        comics.setPublisher("Awesome Publisher");

        rs1 = new ReadStatus();
        rs1.setId(1);
        rs1.setUser(user);
        rs1.setComics(comics);
        rs1.setRead(Boolean.TRUE);

        rs2 = new ReadStatus();
        rs2.setId(2);
        rs2.setUser(user);
        rs2.setComics(comics);
        rs2.setRead(Boolean.FALSE);
    }

    @Test
    void testGetAll() {
        when(service.getAll()).thenReturn(Arrays.asList(rs1, rs2));

        List<ReadStatus> result = controller.getAll();

        assertEquals(2, result.size());
        verify(service, times(1)).getAll();
    }

    @Test
    void testGetByIdFound() {
        when(service.getById(1)).thenReturn(Optional.of(rs1));

        ResponseEntity<ReadStatus> response = controller.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(rs1, response.getBody());
        verify(service, times(1)).getById(1);
    }

    @Test
    void testGetByIdNotFound() {
        when(service.getById(999)).thenReturn(Optional.empty());

        ResponseEntity<ReadStatus> response = controller.getById(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service, times(1)).getById(999);
    }

    @Test
    void testCreate() {
        when(service.create(rs1)).thenReturn(rs1);

        ResponseEntity<ReadStatus> response = controller.create(rs1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(rs1, response.getBody());
        verify(service, times(1)).create(rs1);
    }

    @Test
    void testUpdateFound() {
        when(service.update(1, rs1)).thenReturn(Optional.of(rs1));

        ResponseEntity<ReadStatus> response = controller.update(1, rs1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(rs1, response.getBody());
        verify(service, times(1)).update(1, rs1);
    }

    @Test
    void testUpdateNotFound() {
        when(service.update(999, rs1)).thenReturn(Optional.empty());

        ResponseEntity<ReadStatus> response = controller.update(999, rs1);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(service, times(1)).update(999, rs1);
    }

    @Test
    void testDelete() {
        doNothing().when(service).delete(1);

        ResponseEntity<Void> response = controller.delete(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service, times(1)).delete(1);
    }
}