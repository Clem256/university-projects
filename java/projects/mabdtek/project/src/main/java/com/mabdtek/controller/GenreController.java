package com.mabdtek.controller;

import com.mabdtek.entity.Genre;
import com.mabdtek.service.GenreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/genres")
@Tag(name = "Genres", description = "API for managing genres")
public class GenreController {
    private static final Logger log = LoggerFactory.getLogger(GenreController.class);
    private final GenreService service;

    public GenreController(GenreService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all genres")
    public List<Genre> getAll() {
        log.info("Request: get all genres");
        List<Genre> genres = service.getAll();
        log.debug("Genres retrieved: {}", genres);
        return genres;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a genre by ID")
    @ApiResponse(responseCode = "200", description = "Genre found")
    @ApiResponse(responseCode = "404", description = "Genre not found")
    public ResponseEntity<Genre> getById(@PathVariable Integer id) {
        log.info("Request: get genre with id {}", id);

        return service.getById(id)
                .map(genre -> {
                    log.info("Genre {} found", id);
                    return ResponseEntity.ok(genre);
                })
                .orElseGet(() -> {
                    log.warn("Genre {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @GetMapping("/comic/{ean}")
    @Operation(summary = "Get a list of genre by a comic id")
    @ApiResponse(responseCode = "200", description = "Genre found")
    @ApiResponse(responseCode = "404", description = "Genre not found")
    public ResponseEntity<List<Genre>> getGenresByComics(@PathVariable String ean) {
        log.info("Request: get genres for comic with EAN {}", ean);

        List<Genre> genres = service.getGenresByComicEan(ean);

        if (genres.isEmpty()) {
            log.warn("No genres found for comic EAN {}", ean);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        log.info("Found {} genres for comic EAN {}", genres.size(), ean);
        log.debug("Genres retrieved: {}", genres);
        return new ResponseEntity<>(genres, HttpStatus.OK);
    }


    @PostMapping
    @Operation(summary = "Create a new genre")
    @ApiResponse(responseCode = "201", description = "Genre created")
    public ResponseEntity<Genre> create(@RequestBody Genre genre) {
        log.info("Request: create genre");
        log.debug("Value: {}", genre);
        Genre genreResult = service.create(genre);
        log.info("Genre created with id {}", genreResult.getId());
        return new ResponseEntity<>(genreResult, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing genre")
    @ApiResponse(responseCode = "200", description = "Genre updated")
    @ApiResponse(responseCode = "404", description = "Genre not found")
    public ResponseEntity<Genre> update(@PathVariable Integer id, @RequestBody Genre genre) {
        log.info("Request: update genre {}", id);
        log.debug("Value: {}", genre);
        return service.update(id, genre)
                .map(updated -> {
                    log.info("Genre {} updated", id);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    log.warn("Cannot update: genre {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a genre")
    @ApiResponse(responseCode = "204", description = "Genre deleted")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        log.info("Request: delete genre {}", id);
        service.delete(id);
        log.info("Genre {} deleted", id);
        return ResponseEntity.noContent().build();
    }
}
