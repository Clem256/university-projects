package com.mabdtek.service;

import com.mabdtek.entity.Comment;
import com.mabdtek.repository.CommentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CommentService {
    private static final Logger log = LoggerFactory.getLogger(CommentService.class);

    private final CommentRepository repository;

    public CommentService(CommentRepository repository) {
        this.repository = repository;
    }

    public List<Comment> getAll() {
        log.info("Service: get all comments");
        return repository.findAll();
    }

    public Optional<Comment> getById(Integer id) {
        log.info("Service: get comment with ID {}", id);
        return repository.findById(id);
    }

    public Comment create(Comment comment) {
        log.info("Service: creating a new comment");
        log.debug("Value: {}", comment);

        Comment saved = repository.save(comment);

        log.info("Service: comment created with ID {}", saved.getId());
        return saved;
    }

    public Optional<Comment> update(Integer id, Comment comment) {
        log.info("Service: updating comment with ID {}", id);
        log.debug("Value: {}", comment);

        return repository.findById(id)
                .map(existing -> {

                    log.debug("Existing comment before update: {}", existing);

                    existing.setContent(comment.getContent());
                    existing.setPublishedAt(comment.getPublishedAt());
                    existing.setUser(comment.getUser());
                    existing.setComics(comment.getComics());

                    Comment updated = repository.save(existing);

                    log.info("Service: comment {} updated", id);
                    log.debug("Updated comment: {}", updated);

                    return updated;
                });
    }

    public void delete(Integer id) {
        log.info("Service: deleting comment with ID {}", id);
        repository.deleteById(id);
        log.info("Service: comment {} deleted", id);
    }
}
