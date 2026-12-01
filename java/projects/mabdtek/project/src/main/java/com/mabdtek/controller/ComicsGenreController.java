package com.mabdtek.controller;

import com.mabdtek.entity.ComicsGenre;
import com.mabdtek.service.ComicsGenreService;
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
@RequestMapping("/api/comicsgenres")
@Tag(name = "ComicsGenres", description = "API for managing comics-genre associations")
public class ComicsGenreController
{
    private static final Logger log = LoggerFactory.getLogger(ComicsGenreController.class);

    private final ComicsGenreService service;

    public ComicsGenreController(ComicsGenreService service)
    {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all comics-genre associations")
    public List<ComicsGenre> getAll()
    {
        log.info("Request: get all comics genres");
        List<ComicsGenre> list = service.getAll();
        log.debug("ComicsGenres retrieved: {}", list);
        return list;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a comics-genre association by ID")
    @ApiResponse(responseCode = "200", description = "ComicsGenre found")
    @ApiResponse(responseCode = "404", description = "ComicsGenre not found")
    public ResponseEntity<ComicsGenre> getById(@PathVariable Integer id)
    {
        log.info("Request: get comicsGenre with id {}", id);
        return service.getById(id)
                .map(cg -> {
                    log.info("ComicsGenre {} found", id);
                    return ResponseEntity.ok(cg);
                })
                .orElseGet(() -> {
                    log.warn("ComicsGenre {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @GetMapping("/comics/{comicsId}")
    @Operation(summary = "Get all genres for a given comics ID")
    @ApiResponse(responseCode = "200", description = "ComicsGenres found")
    @ApiResponse(responseCode = "404", description = "No comicsGenres found")
    public ResponseEntity<List<ComicsGenre>> getByComics(@PathVariable String comicsId)
    {
        log.info("Request: get comicsGenres for comics id {}", comicsId);
        List<ComicsGenre> list = service.getByComicsId(comicsId);
        if (list.isEmpty())
        {
            log.warn("No ComicsGenres found for comics {}", comicsId);
            return ResponseEntity.notFound().build();
        }
        log.info("Found {} genres for comics {}", list.size(), comicsId);
        log.debug("ComicsGenres: {}", list);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/genre/{genreId}")
    @Operation(summary = "Get all comics for a given genre ID")
    @ApiResponse(responseCode = "200", description = "ComicsGenres found")
    @ApiResponse(responseCode = "404", description = "No comicsGenres found")
    public ResponseEntity<List<ComicsGenre>> getByGenre(@PathVariable Integer genreId)
    {
        log.info("Request: get comicsGenres for genre id {}", genreId);
        List<ComicsGenre> list = service.getByGenreId(genreId);
        if (list.isEmpty())
        {
            log.warn("No ComicsGenres found for genre {}", genreId);
            return ResponseEntity.notFound().build();
        }
        log.info("Found {} comics for genre {}", list.size(), genreId);
        log.debug("ComicsGenres: {}", list);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/comics/{comicsId}/genre/{genreId}")
    @Operation(summary = "Get comicsGenre by comics ID and genre ID")
    @ApiResponse(responseCode = "200", description = "ComicsGenre found")
    @ApiResponse(responseCode = "404", description = "ComicsGenre not found")
    public ResponseEntity<ComicsGenre> getByComicsAndGenre(@PathVariable String comicsId, @PathVariable Integer genreId)
    {
        log.info("Request: get comicsGenre for comics {} and genre {}", comicsId, genreId);
        return service.getByComicsIdAndGenreId(comicsId, genreId)
                .map(cg -> {
                    log.info("ComicsGenre found for comics {} and genre {}", comicsId, genreId);
                    return ResponseEntity.ok(cg);
                })
                .orElseGet(() -> {
                    log.warn("ComicsGenre not found for comics {} and genre {}", comicsId, genreId);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Operation(summary = "Create a new comics-genre association")
    @ApiResponse(responseCode = "201", description = "ComicsGenre created")
    public ResponseEntity<ComicsGenre> create(@RequestBody ComicsGenre comicsGenre)
    {
        log.info("Request: create comicsGenre");
        log.debug("Value: {}", comicsGenre);
        ComicsGenre result = service.create(comicsGenre);
        log.info("ComicsGenre created with id {}", result.getId());
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing comics-genre association")
    @ApiResponse(responseCode = "200", description = "ComicsGenre updated")
    @ApiResponse(responseCode = "404", description = "ComicsGenre not found")
    public ResponseEntity<ComicsGenre> update(@PathVariable Integer id, @RequestBody ComicsGenre comicsGenre)
    {
        log.info("Request: update comicsGenre {}", id);
        log.debug("Value: {}", comicsGenre);
        return service.update(id, comicsGenre)
                .map(updated -> {
                    log.info("ComicsGenre {} updated", id);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    log.warn("Cannot update: ComicsGenre {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a comics-genre association")
    @ApiResponse(responseCode = "204", description = "ComicsGenre deleted")
    public ResponseEntity<Void> delete(@PathVariable Integer id)
    {
        log.info("Request: delete comicsGenre {}", id);
        service.delete(id);
        log.info("ComicsGenre {} deleted", id);
        return ResponseEntity.noContent().build();
    }
}
