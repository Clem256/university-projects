package com.mabdtek.service;

import com.mabdtek.entity.ContributorRole;
import com.mabdtek.repository.ContributorRoleRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ContributorRoleService
{
    private static final Logger log = LoggerFactory.getLogger(ContributorRoleService.class);

    private final ContributorRoleRepository repository;

    public ContributorRoleService(ContributorRoleRepository repository)
    {
        this.repository = repository;
    }

    public List<ContributorRole> getAll()
    {
        log.info("Service: get all contributor roles");
        return repository.findAll();
    }

    public Optional<ContributorRole> getById(Integer id)
    {
        log.info("Service: get contributor role with ID {}", id);
        return repository.findById(id);
    }

    public ContributorRole create(ContributorRole role)
    {
        log.info("Service: creating new contributor role");
        log.debug("Value: {}", role);

        ContributorRole saved = repository.save(role);

        log.info("Service: contributor role created with ID {}", saved.getId());
        return saved;
    }

    public Optional<ContributorRole> update(Integer id, ContributorRole role)
    {
        log.info("Service: updating contributor role with ID {}", id);
        log.debug("Value: {}", role);

        return repository.findById(id)
                .map(existing -> {
                    log.debug("Existing contributor role before update: {}", existing);

                    if (role.getContributor() != null)
                    {
                        existing.setContributor(role.getContributor());
                    }
                    if (role.getRole() != null)
                    {
                        existing.setRole(role.getRole());
                    }

                    ContributorRole updated = repository.save(existing);

                    log.info("Service: contributor role {} updated", id);
                    log.debug("Updated contributor role: {}", updated);

                    return updated;
                });
    }

    public void delete(Integer id)
    {
        log.info("Service: deleting contributor role with ID {}", id);
        repository.deleteById(id);
        log.info("Service: contributor role {} deleted", id);
    }

    public Optional<ContributorRole> getByContributorId(Integer contributorId)
    {
        log.info("Service: fetching contributor role for contributor ID {}", contributorId);
        Optional<ContributorRole> result = repository.findByContributor_Id(contributorId);
        log.debug("Contributor role found: {}", result);
        return result;
    }
}
