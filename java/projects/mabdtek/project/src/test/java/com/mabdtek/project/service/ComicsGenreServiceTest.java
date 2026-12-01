package com.mabdtek.project.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import com.mabdtek.entity.Comics;
import com.mabdtek.entity.ComicsGenre;
import com.mabdtek.entity.Genre;
import com.mabdtek.repository.ComicsGenreRepository;
import com.mabdtek.service.ComicsGenreService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ComicsGenreServiceTest {

    @Mock
    private ComicsGenreRepository repository;

    @InjectMocks
    private ComicsGenreService service;

    private ComicsGenre cg;
    private Comics comics;
    private Genre genre;

    @BeforeEach
    void setUp() {
        comics = new Comics();
        comics.setEan("9781234567897");
        comics.setSeriesTitle("Series");
        comics.setAlbumTitle("Album");

        genre = new Genre();
        genre.setId(1);
        genre.setGenreName("Adventure");

        cg = new ComicsGenre();
        cg.setId(1);
        cg.setComics(comics);
        cg.setGenre(genre);
    }

    @Test
    void shouldReturnAllComicsGenres() {
        when(repository.findAll()).thenReturn(List.of(cg));

        List<ComicsGenre> result = service.getAll();

        assertEquals(1, result.size());
        verify(repository).findAll();
    }

    @Test
    void shouldGetById() {
        when(repository.findById(1)).thenReturn(Optional.of(cg));

        Optional<ComicsGenre> result = service.getById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
        verify(repository).findById(1);
    }

    @Test
    void shouldCreateComicsGenre() {
        when(repository.save(cg)).thenReturn(cg);

        ComicsGenre created = service.create(cg);

        assertNotNull(created);
        assertEquals(cg, created);
        verify(repository).save(cg);
    }

    @Test
    void shouldUpdateWhenFound() {
        ComicsGenre existing = new ComicsGenre();
        existing.setId(1);
        existing.setComics(comics);
        existing.setGenre(genre);

        Comics newComics = new Comics();
        newComics.setEan("9780000000000");
        newComics.setSeriesTitle("New Series");
        newComics.setAlbumTitle("New Album");

        Genre newGenre = new Genre();
        newGenre.setId(2);
        newGenre.setGenreName("Sci-Fi");

        ComicsGenre payload = new ComicsGenre();
        payload.setComics(newComics);
        payload.setGenre(newGenre);

        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Optional<ComicsGenre> updated = service.update(1, payload);

        assertTrue(updated.isPresent());
        assertEquals(newComics, existing.getComics());
        assertEquals(newGenre, existing.getGenre());
        verify(repository).findById(1);
        verify(repository).save(existing);
    }

    @Test
    void shouldNotUpdateWhenNotFound() {
        ComicsGenre payload = new ComicsGenre();
        when(repository.findById(99)).thenReturn(Optional.empty());

        Optional<ComicsGenre> updated = service.update(99, payload);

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
    void shouldGetByComicsId() {
        when(repository.findByComics_Ean("1")).thenReturn(List.of(cg));

        List<ComicsGenre> list = service.getByComicsId("1");

        assertEquals(1, list.size());
        verify(repository).findByComics_Ean("1");
    }

    @Test
    void shouldGetByGenreId() {
        when(repository.findByGenre_Id(1)).thenReturn(List.of(cg));

        List<ComicsGenre> list = service.getByGenreId(1);

        assertEquals(1, list.size());
        verify(repository).findByGenre_Id(1);
    }

    @Test
    void shouldGetByComicsIdAndGenreId() {
        when(repository.findByComics_EanAndGenre_Id("1", 1)).thenReturn(Optional.of(cg));

        Optional<ComicsGenre> result = service.getByComicsIdAndGenreId("1", 1);

        assertTrue(result.isPresent());
        assertEquals(cg, result.get());
        verify(repository).findByComics_EanAndGenre_Id("1", 1);
    }

    @Test
    void shouldReturnEmptyWhenComicsIdAndGenreIdNotFound() {
        when(repository.findByComics_EanAndGenre_Id("99", 99)).thenReturn(Optional.empty());

        Optional<ComicsGenre> result = service.getByComicsIdAndGenreId("99", 99);

        assertTrue(result.isEmpty());
        verify(repository).findByComics_EanAndGenre_Id("99", 99);
    }
}

