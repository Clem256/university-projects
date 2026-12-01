package com.mabdtek.service;

import com.mabdtek.entity.Genre;
import com.mabdtek.repository.GenreRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class GenreService {
    private static final Logger log = LoggerFactory.getLogger(GenreService.class);

    private final GenreRepository repository;

    public GenreService(GenreRepository repository) {
        this.repository = repository;
    }

    public List<Genre> getAll() {
        log.info("Service: get all genres");
        return repository.findAll();
    }

    public Optional<Genre> getById(Integer id) {
        log.info("Service: get genre with ID {}", id);
        return repository.findById(id);
    }

    public Genre create(Genre genre) {
        log.info("Service: creating new genre");
        log.debug("Value: {}", genre);

        Genre saved = repository.save(genre);

        log.info("Service: genre created with ID {}", saved.getId());
        return saved;
    }

    public Optional<Genre> update(Integer id, Genre genre) {
        log.info("Service: updating genre with ID {}", id);
        log.debug("Value: {}", genre);

        return repository.findById(id)
                .map(existing -> {
                    log.debug("Existing genre before update: {}", existing);

                    existing.setGenreName(genre.getGenreName());

                    Genre updated = repository.save(existing);

                    log.info("Service: genre {} updated", id);
                    log.debug("Updated genre: {}", updated);

                    return updated;
                });
    }

    public void delete(Integer id) {
        log.info("Service: deleting genre with ID {}", id);
        repository.deleteById(id);
        log.info("Service: genre {} deleted", id);
    }

    public List<Genre> getGenresByComicEan(String ean) {
        log.info("Service: fetching genres for comic EAN {}", ean);
        List<Genre> genres = repository.findByComics_Ean(ean);
        log.debug("Genres found: {}", genres);
        return genres;
    }
}
