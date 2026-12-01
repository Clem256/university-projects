package com.mabdtek.project.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import com.mabdtek.entity.Contributor;
import com.mabdtek.entity.ContributorRole;
import com.mabdtek.repository.ContributorRoleRepository;
import com.mabdtek.service.ContributorRoleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ContributorRoleServiceTest {

    @Mock
    private ContributorRoleRepository repository;

    @InjectMocks
    private ContributorRoleService service;

    private ContributorRole cr;
    private Contributor contributor;

    @BeforeEach
    void setUp() {
        contributor = new Contributor();
        contributor.setId(1);
        contributor.setName("John Doe");

        cr = new ContributorRole();
        cr.setId(1);
        cr.setContributor(contributor);
        cr.setRole("Writer");
    }

    @Test
    void shouldReturnAllContributorRoles() {
        when(repository.findAll()).thenReturn(List.of(cr));

        List<ContributorRole> result = service.getAll();

        assertEquals(1, result.size());
        verify(repository).findAll();
    }

    @Test
    void shouldGetById() {
        when(repository.findById(1)).thenReturn(Optional.of(cr));

        Optional<ContributorRole> result = service.getById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
        verify(repository).findById(1);
    }

    @Test
    void shouldCreateContributorRole() {
        when(repository.save(cr)).thenReturn(cr);

        ContributorRole created = service.create(cr);

        assertNotNull(created);
        assertEquals(cr, created);
        verify(repository).save(cr);
    }

    @Test
    void shouldUpdateWhenFound() {
        ContributorRole existing = new ContributorRole();
        existing.setId(1);
        existing.setRole("OldRole");
        existing.setContributor(contributor);

        Contributor newContributor = new Contributor();
        newContributor.setId(2);
        newContributor.setName("Jane Smith");

        ContributorRole payload = new ContributorRole();
        payload.setRole("Editor");
        payload.setContributor(newContributor);

        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Optional<ContributorRole> updated = service.update(1, payload);

        assertTrue(updated.isPresent());
        assertEquals("Editor", existing.getRole());
        assertEquals(newContributor, existing.getContributor());
        verify(repository).findById(1);
        verify(repository).save(existing);
    }

    @Test
    void shouldNotUpdateWhenNotFound() {
        ContributorRole payload = new ContributorRole();
        when(repository.findById(99)).thenReturn(Optional.empty());

        Optional<ContributorRole> updated = service.update(99, payload);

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
    void shouldGetByContributorId() {
        when(repository.findByContributor_Id(1)).thenReturn(Optional.of(cr));

        Optional<ContributorRole> result = service.getByContributorId(1);

        assertTrue(result.isPresent());
        assertEquals(cr, result.get());
        verify(repository).findByContributor_Id(1);
    }

    @Test
    void shouldReturnEmptyWhenContributorIdNotFound() {
        when(repository.findByContributor_Id(99)).thenReturn(Optional.empty());

        Optional<ContributorRole> result = service.getByContributorId(99);

        assertTrue(result.isEmpty());
        verify(repository).findByContributor_Id(99);
    }
}

