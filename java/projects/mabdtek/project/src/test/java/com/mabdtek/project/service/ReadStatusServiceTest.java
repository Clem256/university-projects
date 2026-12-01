package com.mabdtek.project.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import com.mabdtek.entity.Comics;
import com.mabdtek.entity.ReadStatus;
import com.mabdtek.entity.User;
import com.mabdtek.repository.ReadStatusRepository;
import com.mabdtek.service.ReadStatusService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ReadStatusServiceTest {

    @Mock
    private ReadStatusRepository repository;

    @InjectMocks
    private ReadStatusService service;

    private ReadStatus rs;
    private User user;
    private Comics comics;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1);
        user.setUsername("jdoe");
        user.setEmail("jdoe@example.com");
        user.setPassword("pwd");

        comics = new Comics();
        comics.setEan("9781234567897");
        comics.setSeriesTitle("Series");
        comics.setAlbumTitle("Album");

        rs = new ReadStatus();
        rs.setId(1);
        rs.setUser(user);
        rs.setComics(comics);
        rs.setRead(Boolean.TRUE);
    }

    @Test
    void shouldReturnAllReadStatuses() {
        when(repository.findAll()).thenReturn(List.of(rs));

        List<ReadStatus> list = service.getAll();

        assertEquals(1, list.size());
        verify(repository).findAll();
    }

    @Test
    void shouldGetById() {
        when(repository.findById(1)).thenReturn(Optional.of(rs));

        Optional<ReadStatus> result = service.getById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
        verify(repository).findById(1);
    }

    @Test
    void shouldCreateReadStatus() {
        when(repository.save(rs)).thenReturn(rs);

        ReadStatus created = service.create(rs);

        assertNotNull(created);
        assertEquals(rs, created);
        verify(repository).save(rs);
    }

    @Test
    void shouldUpdateWhenFound() {
        ReadStatus existing = new ReadStatus();
        existing.setId(1);
        existing.setRead(Boolean.FALSE);
        existing.setUser(user);
        existing.setComics(comics);

        ReadStatus updatePayload = new ReadStatus();
        User newUser = new User();
        newUser.setId(2);
        updatePayload.setUser(newUser);
        updatePayload.setRead(Boolean.TRUE);

        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Optional<ReadStatus> updated = service.update(1, updatePayload);

        assertTrue(updated.isPresent());
        assertEquals(Boolean.TRUE, existing.getRead());
        assertEquals(newUser, existing.getUser());
        verify(repository).findById(1);
        verify(repository).save(existing);
    }

    @Test
    void shouldNotUpdateWhenNotFound() {
        ReadStatus updatePayload = new ReadStatus();
        when(repository.findById(99)).thenReturn(Optional.empty());

        Optional<ReadStatus> updated = service.update(99, updatePayload);

        assertTrue(updated.isEmpty());
        verify(repository).findById(99);
        verify(repository, never()).save(any());
    }

    @Test
    void shouldDeleteById() {
        doNothing().when(repository).deleteById(1);

        service.delete(1);

        verify(repository).deleteById(1);
    }

    @Test
    void shouldGetReadStatusesByComicEan() {
        when(repository.findByComics_Ean("9781234567897")).thenReturn(List.of(rs));

        List<ReadStatus> list = service.getReadStatusesByComicEan("9781234567897");

        assertEquals(1, list.size());
        verify(repository).findByComics_Ean("9781234567897");
    }

    @Test
    void shouldGetReadStatusesByUserId() {
        when(repository.findByUser_Id(1)).thenReturn(List.of(rs));

        List<ReadStatus> list = service.getReadStatusesByUserId(1);

        assertEquals(1, list.size());
        verify(repository).findByUser_Id(1);
    }

    @Test
    void shouldGetByUserIdAndComicEan() {
        when(repository.findByUser_IdAndComics_Ean(1, "9781234567897")).thenReturn(Optional.of(rs));

        Optional<ReadStatus> opt = service.getByUserIdAndComicEan(1, "9781234567897");

        assertTrue(opt.isPresent());
        assertEquals(rs, opt.get());
        verify(repository).findByUser_IdAndComics_Ean(1, "9781234567897");
    }

    @Test
    void shouldToggleReadWhenPresentAndTrue() {
        ReadStatus existing = new ReadStatus();
        existing.setId(1);
        existing.setRead(Boolean.TRUE);

        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Optional<ReadStatus> toggled = service.toggleRead(1);

        assertTrue(toggled.isPresent());
        assertEquals(Boolean.FALSE, toggled.get().getRead());
        verify(repository).findById(1);
        verify(repository).save(existing);
    }

    @Test
    void shouldToggleReadWhenNullToTrue() {
        ReadStatus existing = new ReadStatus();
        existing.setId(2);
        existing.setRead(null);

        when(repository.findById(2)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Optional<ReadStatus> toggled = service.toggleRead(2);

        assertTrue(toggled.isPresent());
        assertEquals(Boolean.TRUE, toggled.get().getRead());
        verify(repository).findById(2);
        verify(repository).save(existing);
    }

    @Test
    void toggleReadNotFoundReturnsEmpty() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        Optional<ReadStatus> toggled = service.toggleRead(99);

        assertTrue(toggled.isEmpty());
        verify(repository).findById(99);
        verify(repository, never()).save(any());
    }
}
