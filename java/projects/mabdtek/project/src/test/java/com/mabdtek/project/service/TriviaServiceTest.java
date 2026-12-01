package com.mabdtek.project.service;

import com.mabdtek.entity.Trivia;
import com.mabdtek.repository.TriviaRepository;
import com.mabdtek.service.TriviaService;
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
class TriviaServiceTest {
    @Mock
    private TriviaRepository triviaRepository;

    @InjectMocks
    private TriviaService triviaService;

    @Test
    void shouldReturnAllTrivia(){
        Trivia trivia = new Trivia();
        trivia.setId(1);

        when(triviaRepository.findAll()).thenReturn(List.of(trivia));

        List<Trivia> trivias = triviaService.getAll();

        assertEquals(1, trivias.size());
        verify(triviaRepository).findAll();
    }

    @Test
    void shouldGetTriviaById() {
        Trivia trivia = new Trivia();
        trivia.setId(1);

        when(triviaRepository.findById(1)).thenReturn(Optional.of(trivia));

        Optional<Trivia> result = triviaService.getById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
    }

    @Test
    void shouldCreateTrivia() {
        Trivia trivia = new Trivia();
        when(triviaRepository.save(trivia)).thenReturn(trivia);

        Trivia createdTrivia = triviaService.create(trivia);

        assertNotNull(createdTrivia);
        verify(triviaRepository).save(trivia);
    }

    @Test
    void shouldUpdateTrivia() {
        Trivia existingTrivia = new Trivia();
        existingTrivia.setId(1);

        Trivia trivia = new Trivia();
        trivia.setTriviaText("L'auteur a remporté le prix de la BD de l'année.");

        when(triviaService.getById(1)).thenReturn(Optional.of(existingTrivia));
        when(triviaRepository.save(existingTrivia)).thenReturn(existingTrivia);

        Optional<Trivia> result = triviaService.update(1, trivia);

        assertTrue(result.isPresent());
        assertEquals("L'auteur a remporté le prix de la BD de l'année.", existingTrivia.getTriviaText());
        verify(triviaRepository).findById(1);
        verify(triviaRepository).save(existingTrivia);
    }

    @Test
    void shouldDeleteTrivia() {
        triviaService.delete(1);
        verify(triviaRepository).deleteById(1);
    }
}
