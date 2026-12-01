package com.mabdtek.service;

import com.mabdtek.entity.Trivia;
import com.mabdtek.repository.TriviaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TriviaService {
    private static final Logger log = LoggerFactory.getLogger(TriviaService.class);

    private final TriviaRepository repository;

    public TriviaService(TriviaRepository repository) {
        this.repository = repository;
    }

    public List<Trivia> getAll() {
        log.info("Service: get all trivias");
        return repository.findAll();
    }

    public Optional<Trivia> getById(Integer id) {
        log.info("Service: get trivia with ID {}", id);
        return repository.findById(id);
    }

    public Trivia create(Trivia trivia) {
        log.info("Service: creating new trivia");
        log.debug("Value: {}", trivia);

        Trivia saved = repository.save(trivia);

        log.info("Service: trivia created with ID {}", saved.getId());
        return saved;    }

    public Optional<Trivia> update(Integer id, Trivia trivia) {
        log.info("Service: updating trivia with ID {}", id);
        log.debug("Value: {}", trivia);

        return repository.findById(id)
                .map(existing -> {
                    log.debug("Existing trivia before update: {}", existing);

                    existing.setComics(trivia.getComics());
                    existing.setTriviaText(trivia.getTriviaText());

                    Trivia updated = repository.save(existing);

                    log.info("Service: trivia {} updated", id);
                    log.debug("Updated trivia: {}", updated);

                    return updated;
                });
    }

    public void delete(Integer id) {
        log.info("Service: deleting trivia with ID {}", id);
        repository.deleteById(id);
        log.info("Service: trivia {} deleted", id);
    }

    public List<Trivia> getTriviasByComicEan(String ean) {
        log.info("Service: fetching trivias for comic EAN {}", ean);
        List<Trivia> trivias = repository.findByComics_Ean(ean);
        log.debug("Trivias found: {}", trivias);
        return trivias;
    }
}
