package com.mabdtek.service;

import com.mabdtek.entity.Comics;
import com.mabdtek.repository.ComicsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ComicsService {
    private static final Logger log = LoggerFactory.getLogger(ComicsService.class);

    private final ComicsRepository repository;

    public ComicsService(ComicsRepository repository) {
        this.repository = repository;
    }

    public List<Comics> getAll() {
        log.info("Service: get all comics");
        return repository.findAll();
    }

    public Optional<Comics> getById(String ean) {
        log.info("Service: get comic with EAN {}", ean);
        return repository.findById(ean);
    }

    public Comics create(Comics comics) {
        log.info("Service: creating comic");
        log.debug("Value: {}", comics);

        Comics saved = repository.save(comics);

        log.info("Service: comic created with EAN {}", saved.getEan());
        return saved;
    }

    public Optional<Comics> update(String ean, Comics comics) {
        log.info("Service: updating comic {}", ean);
        log.debug("Value: {}", comics);
        return repository.findById(ean)
                .map(existing -> {
                    log.debug("Existing comic before update: {}", existing);

                    existing.setSeriesTitle(comics.getSeriesTitle());
                    existing.setAlbumTitle(comics.getAlbumTitle());
                    existing.setTome(comics.getTome());
                    existing.setPublicationDate(comics.getPublicationDate());
                    existing.setPublisher(comics.getPublisher());
                    existing.setGenres(comics.getGenres());
                    existing.setContributors(comics.getContributors());

                    Comics updated = repository.save(existing);

                    log.info("Service: comic {} updated", ean);
                    log.debug("Updated comic: {}", updated);

                    return updated;
                });
    }

    public void delete(String ean) {
        log.info("Service: deleting comic {}", ean);
        repository.deleteById(ean);
        log.info("Service: comic {} deleted", ean);
    }
}
