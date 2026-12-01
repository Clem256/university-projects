package com.mabdtek.service;

import com.mabdtek.entity.ComicsGenre;
import com.mabdtek.repository.ComicsGenreRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ComicsGenreService
{

    private static final Logger log = LoggerFactory.getLogger(ComicsGenreService.class);

    private final ComicsGenreRepository repository;

    public ComicsGenreService(ComicsGenreRepository repository)
    {
        this.repository = repository;
    }

    public List<ComicsGenre> getAll()
    {
        log.info("Service: get all comics genres");
        return repository.findAll();
    }

    public Optional<ComicsGenre> getById(Integer id)
    {
        log.info("Service: get comics genre with ID {}", id);
        return repository.findById(id);
    }

    public ComicsGenre create(ComicsGenre comicsGenre)
    {
        log.info("Service: creating new comics genre association");
        log.debug("Value: {}", comicsGenre);

        ComicsGenre saved = repository.save(comicsGenre);

        log.info("Service: comics genre created with ID {}", saved.getId());
        return saved;
    }

    public Optional<ComicsGenre> update(Integer id, ComicsGenre comicsGenre)
    {
        log.info("Service: updating comics genre with ID {}", id);
        log.debug("Value: {}", comicsGenre);

        return repository.findById(id)
                .map(existing -> {
                    log.debug("Existing comics genre before update: {}", existing);

                    if (comicsGenre.getComics() != null)
                    {
                        existing.setComics(comicsGenre.getComics());
                    }
                    if (comicsGenre.getGenre() != null)
                    {
                        existing.setGenre(comicsGenre.getGenre());
                    }

                    ComicsGenre updated = repository.save(existing);

                    log.info("Service: comics genre {} updated", id);
                    log.debug("Updated comics genre: {}", updated);

                    return updated;
                });
    }

    public void delete(Integer id)
    {
        log.info("Service: deleting comics genre with ID {}", id);
        repository.deleteById(id);
        log.info("Service: comics genre {} deleted", id);
    }

    public List<ComicsGenre> getByComicsId(String comicsId)
    {
        log.info("Service: fetching genres for comics ID {}", comicsId);
        List<ComicsGenre> list = repository.findByComics_Ean(comicsId);
        log.debug("Comics genres found: {}", list);
        return list;
    }

    public List<ComicsGenre> getByGenreId(Integer genreId)
    {
        log.info("Service: fetching comics for genre ID {}", genreId);
        List<ComicsGenre> list = repository.findByGenre_Id(genreId);
        log.debug("Comics genres found: {}", list);
        return list;
    }

    public Optional<ComicsGenre> getByComicsIdAndGenreId(String comicsId, Integer genreId)
    {
        log.info("Service: fetching comicsGenre for comics ID {} and genre ID {}", comicsId, genreId);
        Optional<ComicsGenre> result = repository.findByComics_EanAndGenre_Id(comicsId, genreId);
        log.debug("ComicsGenre found: {}", result);
        return result;
    }
}
