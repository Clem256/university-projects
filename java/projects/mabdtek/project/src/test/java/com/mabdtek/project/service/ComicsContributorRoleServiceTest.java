package com.mabdtek.project.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import com.mabdtek.entity.Comics;
import com.mabdtek.entity.ComicsContributorRole;
import com.mabdtek.entity.ContributorRole;
import com.mabdtek.repository.ComicsContributorRoleRepository;
import com.mabdtek.service.ComicsContributorRoleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ComicsContributorRoleServiceTest {

    @Mock
    private ComicsContributorRoleRepository repository;

    @InjectMocks
    private ComicsContributorRoleService service;

    private ComicsContributorRole ccr;
    private Comics comics;
    private ContributorRole contributorRole;

    @BeforeEach
    void setUp() {
        comics = new Comics();
        comics.setEan("9781234567897");
        comics.setSeriesTitle("Series");
        comics.setAlbumTitle("Album");

        contributorRole = new ContributorRole();
        contributorRole.setId(1);
        contributorRole.setRole("Writer");

        ccr = new ComicsContributorRole();
        ccr.setId(1);
        ccr.setComics(comics);
        ccr.setContributorRole(contributorRole);
    }

    @Test
    void shouldReturnAllComicsContributorRoles() {
        when(repository.findAll()).thenReturn(List.of(ccr));

        List<ComicsContributorRole> result = service.getAll();

        assertEquals(1, result.size());
        verify(repository).findAll();
    }

    @Test
    void shouldGetById() {
        when(repository.findById(1)).thenReturn(Optional.of(ccr));

        Optional<ComicsContributorRole> result = service.getById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
        verify(repository).findById(1);
    }

    @Test
    void shouldCreateComicsContributorRole() {
        when(repository.save(ccr)).thenReturn(ccr);

        ComicsContributorRole created = service.create(ccr);

        assertNotNull(created);
        assertEquals(ccr, created);
        verify(repository).save(ccr);
    }

    @Test
    void shouldUpdateWhenFound() {
        ComicsContributorRole existing = new ComicsContributorRole();
        existing.setId(1);
        existing.setComics(comics);
        existing.setContributorRole(contributorRole);

        Comics newComics = new Comics();
        newComics.setEan("9780000000000");
        newComics.setSeriesTitle("New Series");
        newComics.setAlbumTitle("New Album");

        ContributorRole newContributorRole = new ContributorRole();
        newContributorRole.setId(2);
        newContributorRole.setRole("Editor");

        ComicsContributorRole payload = new ComicsContributorRole();
        payload.setComics(newComics);
        payload.setContributorRole(newContributorRole);

        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Optional<ComicsContributorRole> updated = service.update(1, payload);

        assertTrue(updated.isPresent());
        assertEquals(newComics, existing.getComics());
        assertEquals(newContributorRole, existing.getContributorRole());
        verify(repository).findById(1);
        verify(repository).save(existing);
    }

    @Test
    void shouldNotUpdateWhenNotFound() {
        ComicsContributorRole payload = new ComicsContributorRole();
        when(repository.findById(99)).thenReturn(Optional.empty());

        Optional<ComicsContributorRole> updated = service.update(99, payload);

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
    void shouldGetByComicsEan() {
        when(repository.findByComics_Ean("9781234567897")).thenReturn(List.of(ccr));

        List<ComicsContributorRole> list = service.getByComicsEan("9781234567897");

        assertEquals(1, list.size());
        verify(repository).findByComics_Ean("9781234567897");
    }

    @Test
    void shouldGetByContributorRoleId() {
        when(repository.findByContributorRole_Id(1)).thenReturn(List.of(ccr));

        List<ComicsContributorRole> list = service.getByContributorRoleId(1);

        assertEquals(1, list.size());
        verify(repository).findByContributorRole_Id(1);
    }

    @Test
    void shouldGetByComicsEanAndContributorRoleId() {
        when(repository.findByComics_EanAndContributorRole_Id("9781234567897", 1)).thenReturn(Optional.of(ccr));

        Optional<ComicsContributorRole> result = service.getByComicsEanAndContributorRoleId("9781234567897", 1);

        assertTrue(result.isPresent());
        assertEquals(ccr, result.get());
        verify(repository).findByComics_EanAndContributorRole_Id("9781234567897", 1);
    }

    @Test
    void shouldReturnEmptyWhenComicsEanAndContributorRoleIdNotFound() {
        when(repository.findByComics_EanAndContributorRole_Id("9999999999999", 99)).thenReturn(Optional.empty());

        Optional<ComicsContributorRole> result = service.getByComicsEanAndContributorRoleId("9999999999999", 99);

        assertTrue(result.isEmpty());
        verify(repository).findByComics_EanAndContributorRole_Id("9999999999999", 99);
    }
}

