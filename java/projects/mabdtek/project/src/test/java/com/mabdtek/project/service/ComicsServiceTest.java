package com.mabdtek.project.service;

import com.mabdtek.entity.Comics;
import com.mabdtek.repository.ComicsRepository;
import com.mabdtek.service.ComicsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ComicsServiceTest {

    @Mock
    private ComicsRepository comicsRepository;

    @InjectMocks
    private ComicsService comicsService;

    @Test
    void shouldReturnAllComics(){
        Comics comic = new Comics();
        comic.setEan("1234567891234");

        when(comicsRepository.findAll()).thenReturn(List.of(comic));

        List<Comics> comics = comicsService.getAll();

        assertEquals(1, comics.size());
        verify(comicsRepository).findAll();
    }

    @Test
    void shouldGetComicsById() {
        Comics comic = new Comics();
        comic.setEan("1234567891234");

        when(comicsRepository.findById("1234567891234")).thenReturn(Optional.of(comic));

        Optional<Comics> result = comicsService.getById("1234567891234");

        assertTrue(result.isPresent());
        assertEquals("1234567891234", result.get().getEan());
    }

    @Test
    void shouldCreateComics() {
        Comics comic = new Comics();
        when(comicsRepository.save(comic)).thenReturn(comic);

        Comics createdComics = comicsService.create(comic);

        assertNotNull(createdComics);
        verify(comicsRepository).save(comic);
    }

    @Test
    void shouldUpdateComics() {
        Comics existingComics = new Comics();
        existingComics.setEan("1234567891234");

        Comics comics = new Comics();
        comics.setAlbumTitle("Astérix");

        when(comicsService.getById("1234567891234")).thenReturn(Optional.of(existingComics));
        when(comicsRepository.save(existingComics)).thenReturn(existingComics);

        Optional<Comics> result = comicsService.update("1234567891234", comics);

        assertTrue(result.isPresent());
        assertEquals("Astérix", existingComics.getAlbumTitle());
        verify(comicsRepository).findById("1234567891234");
        verify(comicsRepository).save(existingComics);
    }

    @Test
    void shouldDeleteComics() {
        comicsService.delete("1234567891234");
        verify(comicsRepository).deleteById("1234567891234");
    }
}

