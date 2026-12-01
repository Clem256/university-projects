package com.mabdtek.project.service;

import com.mabdtek.entity.Contributor;
import com.mabdtek.repository.ContributorRepository;
import com.mabdtek.service.ContributorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ContributorServiceTest {
    @Mock
    private ContributorRepository contributorRepository;

    @InjectMocks
    private ContributorService contributorService;

    @Test
    void shouldReturnAllContributor(){
        Contributor contributor = new Contributor();
        contributor.setId(1);

        when(contributorRepository.findAll()).thenReturn(List.of(contributor));

        List<Contributor> contributors = contributorService.getAll();

        assertEquals(1, contributors.size());
        verify(contributorRepository).findAll();
    }

    @Test
    void shouldGetContributorById() {
        Contributor contributor = new Contributor();
        contributor.setId(1);

        when(contributorRepository.findById(1)).thenReturn(Optional.of(contributor));

        Optional<Contributor> result = contributorService.getById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
    }

    @Test
    void shouldCreateContributor() {
        Contributor contributor = new Contributor();
        when(contributorRepository.save(contributor)).thenReturn(contributor);

        Contributor createdContributor = contributorService.create(contributor);

        assertNotNull(createdContributor);
        verify(contributorRepository).save(contributor);
    }

    @Test
    void shouldUpdateContributor() {
        Contributor existingContributor = new Contributor();
        existingContributor.setId(1);

        Contributor contributor = new Contributor();
        contributor.setFirstName("Clément");

        when(contributorService.getById(1)).thenReturn(Optional.of(existingContributor));
        when(contributorRepository.save(existingContributor)).thenReturn(existingContributor);

        Optional<Contributor> result = contributorService.update(1, contributor);

        assertTrue(result.isPresent());
        assertEquals("Clément", existingContributor.getFirstName());
        verify(contributorRepository).findById(1);
        verify(contributorRepository).save(existingContributor);
    }

    @Test
    void shouldDeleteContributor() {
        contributorService.delete(1);
        verify(contributorRepository).deleteById(1);
    }
}


