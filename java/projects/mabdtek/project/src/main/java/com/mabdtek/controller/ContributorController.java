package com.mabdtek.controller;

import com.mabdtek.entity.Contributor;
import com.mabdtek.service.ContributorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contributors")
@Tag(name = "Contributors", description = "API for managing contributors")
public class ContributorController {
    private static final Logger log = LoggerFactory.getLogger(ContributorController.class);

    private final ContributorService service;

    public ContributorController(ContributorService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all contributors")
    public List<Contributor> getAll() {
        log.info("Request: get all contributors");
        List<Contributor> contributors = service.getAll();
        log.debug("Contributors retrieved: {}", contributors);
        return contributors;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a contributor by ID")
    @ApiResponse(responseCode = "200", description = "Contributor found")
    @ApiResponse(responseCode = "404", description = "Contributor not found")
    public ResponseEntity<Contributor> getById(@PathVariable Integer id) {
        log.info("Request: get contributor with id {}", id);

        return service.getById(id)
                .map(contributor -> {
                    log.info("Contributor {} found", id);
                    return ResponseEntity.ok(contributor);
                })
                .orElseGet(() -> {
                    log.warn("Contributor {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Operation(summary = "Create a new contributor")
    @ApiResponse(responseCode = "201", description = "Contributor created")
    public ResponseEntity<Contributor> create(@RequestBody Contributor contributor) {
        log.info("Request: create contributor");
        log.debug("Value: {}", contributor);

        Contributor c = service.create(contributor);

        log.info("Contributor created with id {}", c.getId());
        return new ResponseEntity<>(c, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing contributor")
    @ApiResponse(responseCode = "200", description = "Contributor updated")
    @ApiResponse(responseCode = "404", description = "Contributor not found")
    public ResponseEntity<Contributor> update(@PathVariable Integer id, @RequestBody Contributor contributor) {
        log.info("Request: update contributor {}", id);
        log.debug("Value: {}", contributor);

        return service.update(id, contributor)
                .map(updated -> {
                    log.info("Contributor {} updated", id);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    log.warn("Cannot update: contributor {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a contributor")
    @ApiResponse(responseCode = "204", description = "Contributor deleted")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        log.info("Request: delete contributor {}", id);
        service.delete(id);
        log.info("Contributor {} deleted", id);
        return ResponseEntity.noContent().build();
    }
}
