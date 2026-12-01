package com.mabdtek.service;

import com.mabdtek.entity.Contributor;
import com.mabdtek.repository.ContributorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ContributorService {
    private static final Logger log = LoggerFactory.getLogger(ContributorService.class);

    private final ContributorRepository repository;

    public ContributorService(ContributorRepository repository) {
        this.repository = repository;
    }

    public List<Contributor> getAll() {
        log.info("Service: get all contributors");
        return repository.findAll();
    }

    public Optional<Contributor> getById(Integer id) {
        log.info("Service: get contributor with ID {}", id);
        return repository.findById(id);
    }

    public Contributor create(Contributor contributor) {
        log.info("Service: creating new contributor");
        log.debug("Value: {}", contributor);

        Contributor saved = repository.save(contributor);

        log.info("Service: contributor created with ID {}", saved.getId());
        return saved;
    }

    public Optional<Contributor> update(Integer id, Contributor contributor) {
        log.info("Service: updating contributor with ID {}", id);
        log.debug("Value: {}", contributor);

        return repository.findById(id)
                .map(existing -> {

                    log.debug("Existing contributor before update: {}", existing);

                    existing.setName(contributor.getName());
                    existing.setFirstName(contributor.getFirstName());

                    Contributor updated = repository.save(existing);

                    log.info("Service: contributor {} updated", id);
                    log.debug("Updated contributor: {}", updated);

                    return updated;
                });
    }

    public void delete(Integer id) {
        log.info("Service: deleting contributor with ID {}", id);
        repository.deleteById(id);
        log.info("Service: contributor {} deleted", id);
    }
}
