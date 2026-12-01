package com.mabdtek.service;

import com.mabdtek.entity.ComicsContributorRole;
import com.mabdtek.repository.ComicsContributorRoleRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ComicsContributorRoleService
{

    private static final Logger log = LoggerFactory.getLogger(ComicsContributorRoleService.class);

    private final ComicsContributorRoleRepository repository;

    public ComicsContributorRoleService(ComicsContributorRoleRepository repository)
    {
        this.repository = repository;
    }

    public List<ComicsContributorRole> getAll()
    {
        log.info("Service: get all comics-contributor roles");
        return repository.findAll();
    }

    public Optional<ComicsContributorRole> getById(Integer id)
    {
        log.info("Service: get comicsContributorRole with ID {}", id);
        return repository.findById(id);
    }

    public ComicsContributorRole create(ComicsContributorRole entity)
    {
        log.info("Service: creating new comicsContributorRole");
        log.debug("Value: {}", entity);

        ComicsContributorRole saved = repository.save(entity);

        log.info("Service: comicsContributorRole created with ID {}", saved.getId());
        return saved;
    }

    public Optional<ComicsContributorRole> update(Integer id, ComicsContributorRole entity)
    {
        log.info("Service: updating comicsContributorRole with ID {}", id);
        log.debug("Value: {}", entity);

        return repository.findById(id)
                .map(existing -> {
                    log.debug("Existing comicsContributorRole before update: {}", existing);

                    if (entity.getContributorRole() != null)
                    {
                        existing.setContributorRole(entity.getContributorRole());
                    }
                    if (entity.getComics() != null)
                    {
                        existing.setComics(entity.getComics());
                    }

                    ComicsContributorRole updated = repository.save(existing);

                    log.info("Service: comicsContributorRole {} updated", id);
                    log.debug("Updated comicsContributorRole: {}", updated);

                    return updated;
                });
    }

    public void delete(Integer id) {
        log.info("Service: deleting comicsContributorRole with ID {}", id);
        repository.deleteById(id);
        log.info("Service: comicsContributorRole {} deleted", id);
    }

    public List<ComicsContributorRole> getByComicsEan(String comicsEan) {
        log.info("Service: fetching contributor roles for comics EAN {}", comicsEan);
        List<ComicsContributorRole> list = repository.findByComics_Ean(comicsEan);
        log.debug("Found: {}", list);
        return list;
    }

    public List<ComicsContributorRole> getByContributorRoleId(Integer contributorRoleId)
    {
        log.info("Service: fetching comics for contributorRole ID {}", contributorRoleId);
        List<ComicsContributorRole> list = repository.findByContributorRole_Id(contributorRoleId);
        log.debug("Found: {}", list);
        return list;
    }

    public Optional<ComicsContributorRole> getByComicsEanAndContributorRoleId(String comicsEan, Integer contributorRoleId)
    {
        log.info("Service: fetching comicsContributorRole for comics EAN {} and contributorRole ID {}", comicsEan, contributorRoleId);
        Optional<ComicsContributorRole> result = repository.findByComics_EanAndContributorRole_Id(comicsEan, contributorRoleId);
        log.debug("Found: {}", result);
        return result;
    }
}
