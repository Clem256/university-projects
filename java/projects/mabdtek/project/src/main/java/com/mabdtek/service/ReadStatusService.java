package com.mabdtek.service;

import com.mabdtek.entity.ReadStatus;
import com.mabdtek.repository.ReadStatusRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ReadStatusService
{
    private static final Logger log = LoggerFactory.getLogger(ReadStatusService.class);

    private final ReadStatusRepository repository;

    public ReadStatusService(ReadStatusRepository repository)
    {
        this.repository = repository;
    }

    public List<ReadStatus> getAll()
    {
        log.info("Service: get all read statuses");
        return repository.findAll();
    }

    public Optional<ReadStatus> getById(Integer id)
    {
        log.info("Service: get read status with ID {}", id);
        return repository.findById(id);
    }

    public ReadStatus create(ReadStatus readStatus)
    {
        log.info("Service: creating new read status");
        log.debug("Value: {}", readStatus);

        ReadStatus saved = repository.save(readStatus);

        log.info("Service: read status created with ID {}", saved.getId());
        return saved;
    }

    public Optional<ReadStatus> update(Integer id, ReadStatus readStatus)
    {
        log.info("Service: updating read status with ID {}", id);
        log.debug("Value: {}", readStatus);

        return repository.findById(id)
                .map(existing -> {
                    log.debug("Existing read status before update: {}", existing);

                    if (readStatus.getUser() != null)
                    {
                        existing.setUser(readStatus.getUser());
                    }
                    if (readStatus.getComics() != null)
                    {
                        existing.setComics(readStatus.getComics());
                    }
                    if (readStatus.getRead() != null)
                    {
                        existing.setRead(readStatus.getRead());
                    }

                    ReadStatus updated = repository.save(existing);

                    log.info("Service: read status {} updated", id);
                    log.debug("Updated read status: {}", updated);

                    return updated;
                });
    }

    public void delete(Integer id)
    {
        log.info("Service: deleting read status with ID {}", id);
        repository.deleteById(id);
        log.info("Service: read status {} deleted", id);
    }

    public List<ReadStatus> getReadStatusesByComicEan(String ean)
    {
        log.info("Service: fetching read statuses for comic EAN {}", ean);
        List<ReadStatus> statuses = repository.findByComics_Ean(ean);
        log.debug("Read statuses found: {}", statuses);
        return statuses;
    }

    public List<ReadStatus> getReadStatusesByUserId(Integer userId)
    {
        log.info("Service: fetching read statuses for user ID {}", userId);
        List<ReadStatus> statuses = repository.findByUser_Id(userId);
        log.debug("Read statuses found: {}", statuses);
        return statuses;
    }

    public Optional<ReadStatus> getByUserIdAndComicEan(Integer userId, String ean)
    {
        log.info("Service: fetching read status for user {} and comic EAN {}", userId, ean);
        Optional<ReadStatus> status = repository.findByUser_IdAndComics_Ean(userId, ean);
        log.debug("Read status found: {}", status);
        return status;
    }

    public Optional<ReadStatus> toggleRead(Integer id)
    {
        log.info("Service: toggling read status for ID {}", id);
        return repository.findById(id)
                .map(existing -> {
                    Boolean current = existing.getRead();
                    existing.setRead(current == null ? Boolean.TRUE : !current);
                    ReadStatus updated = repository.save(existing);
                    log.info("Service: read status {} toggled to {}", id, updated.getRead());
                    return updated;
                });
    }
}
