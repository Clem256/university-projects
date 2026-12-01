package com.mabdtek.project.service;

import com.mabdtek.entity.Genre;
import com.mabdtek.repository.GenreRepository;
import com.mabdtek.service.GenreService;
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
class GenreServiceTest {
    @Mock
    private GenreRepository genreRepository;

    @InjectMocks
    private GenreService genreService;

    @Test
    void shouldReturnAllGenre(){
        Genre genre = new Genre();
        genre.setId(1);

        when(genreRepository.findAll()).thenReturn(List.of(genre));

        List<Genre> genres = genreService.getAll();

        assertEquals(1, genres.size());
        verify(genreRepository).findAll();
    }

    @Test
    void shouldGetGenreById() {
        Genre genre = new Genre();
        genre.setId(1);

        when(genreRepository.findById(1)).thenReturn(Optional.of(genre));

        Optional<Genre> result = genreService.getById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
    }

    @Test
    void shouldCreateGenre() {
        Genre genre = new Genre();
        when(genreRepository.save(genre)).thenReturn(genre);

        Genre createdGenre = genreService.create(genre);

        assertNotNull(createdGenre);
        verify(genreRepository).save(genre);
    }

    @Test
    void shouldUpdateGenre() {
        Genre existingGenre = new Genre();
        existingGenre.setId(1);

        Genre genre = new Genre();
        genre.setGenreName("SF");

        when(genreService.getById(1)).thenReturn(Optional.of(existingGenre));
        when(genreRepository.save(existingGenre)).thenReturn(existingGenre);

        Optional<Genre> result = genreService.update(1, genre);

        assertTrue(result.isPresent());
        assertEquals("SF", existingGenre.getGenreName());
        verify(genreRepository).findById(1);
        verify(genreRepository).save(existingGenre);
    }

    @Test
    void shouldDeleteGenre() {
        genreService.delete(1);
        verify(genreRepository).deleteById(1);
    }
}



