package com.mabdtek.service;

import com.mabdtek.entity.User;
import com.mabdtek.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository repository;
    private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> getAll() {
        log.info("Service: get all users");
        return repository.findAll();
    }

    public Optional<User> getById(Integer id) {
        log.info("Service: get user with ID {}", id);
        return repository.findById(id);
    }

    public User create(User user) {
        log.info("Service: creating new user");
        log.debug("Value: {}", user);

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        User saved = repository.save(user);
        log.info("Service: user created with ID {}", saved.getId());
        
        return saved;
    }

    public Optional<User> update(Integer id, User user) {
        log.info("Service: updating user with ID {}", id);
        log.debug("Value: {}", user);

        return repository.findById(id)
                .map(existing -> {
                    log.debug("Existing user before update: {}", existing);

                    existing.setUsername(user.getUsername());
                    existing.setPassword(user.getPassword());
                    existing.setEmail(user.getEmail());

                    User updated = repository.save(existing);

                    log.info("Service: user {} updated", id);
                    log.debug("Updated user: {}", updated);

                    return updated;
                });
    }

    public void delete(Integer id) {
        log.info("Service: deleting user with ID {}", id);
        repository.deleteById(id);
        log.info("Service: user {} deleted", id);
    }
}
