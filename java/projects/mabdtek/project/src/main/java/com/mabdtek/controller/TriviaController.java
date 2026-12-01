package com.mabdtek.controller;

import com.mabdtek.entity.Trivia;
import com.mabdtek.service.TriviaService;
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
@RequestMapping("/api/trivias")
@Tag(name = "Trivias", description = "API for managing trivias")
public class TriviaController {
    private static final Logger log = LoggerFactory.getLogger(TriviaController.class);

    private final TriviaService service;

    public TriviaController(TriviaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all trivias")
    public List<Trivia> getAll() {
        log.info("Request: get all trivias");
        List<Trivia> trivias = service.getAll();
        log.debug("Trivias retrieved: {}", trivias);
        return trivias;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a trivia by ID")
    @ApiResponse(responseCode = "200", description = "Trivia found")
    @ApiResponse(responseCode = "404", description = "Trivia not found")
    public ResponseEntity<Trivia> getById(@PathVariable Integer id) {
        log.info("Request: get trivia with id {}", id);
        return service.getById(id)
                .map(trivia -> {
                    log.info("Trivia {} found", id);
                    return ResponseEntity.ok(trivia);
                })
                .orElseGet(() -> {
                    log.warn("Trivia {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @GetMapping("/comic/{ean}")
    @Operation(summary = "Get a list of trivia by a comic id")
    @ApiResponse(responseCode = "200", description = "Trivia found")
    @ApiResponse(responseCode = "404", description = "Trivia not found")
    public ResponseEntity<List<Trivia>> getByComics(@PathVariable String ean)
    {
        log.info("Request: get trivias for comic with EAN {}", ean);
        List<Trivia> trivias = service.getTriviasByComicEan(ean);

        if (trivias.isEmpty()) {
            log.warn("No trivias found for comic EAN {}", ean);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        log.info("Found {} trivias for comic EAN {}", trivias.size(), ean);
        log.debug("Trivias retrieved: {}", trivias);

        return new ResponseEntity<>(trivias, HttpStatus.OK);
    }


    @PostMapping
    @Operation(summary = "Create a new trivia")
    @ApiResponse(responseCode = "201", description = "Trivia created")
    public ResponseEntity<Trivia> create(@RequestBody Trivia trivia) {
        log.info("Request: create trivia");
        log.debug("Value: {}", trivia);
        Trivia triviaResult = service.create(trivia);

        log.info("Trivia created with id {}", triviaResult.getId());

        return new ResponseEntity<>(triviaResult, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing trivia")
    @ApiResponse(responseCode = "200", description = "Trivia updated")
    @ApiResponse(responseCode = "404", description = "Trivia not found")
    public ResponseEntity<Trivia> update(@PathVariable Integer id, @RequestBody Trivia trivia) {
        log.info("Request: update trivia {}", id);
        log.debug("Value: {}", trivia);

        return service.update(id, trivia)
                .map(updated -> {
                    log.info("Trivia {} updated", id);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    log.warn("Cannot update: trivia {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a trivia")
    @ApiResponse(responseCode = "204", description = "Trivia deleted")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        log.info("Request: delete trivia {}", id);
        service.delete(id);
        log.info("Trivia {} deleted", id);
        return ResponseEntity.noContent().build();
    }
}
