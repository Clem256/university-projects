package com.mabdtek.controller;

import com.mabdtek.entity.Comics;
import com.mabdtek.service.ComicsService;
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
@RequestMapping("/api/comics")
@Tag(name = "Comics", description = "API for managing comics")
public class ComicsController {
    private static final Logger log = LoggerFactory.getLogger(ComicsController.class);

    private final ComicsService service;

    public ComicsController(ComicsService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all comics")
    public List<Comics> getAll() {
        log.info("Request: get all comics");
        List<Comics> comics = service.getAll();
        log.debug("Comics retrieved: {}", comics);
        return comics;
    }

    @GetMapping("/{ean}")
    @Operation(summary = "Get a comic by EAN")
    @ApiResponse(responseCode = "200", description = "Comic found")
    @ApiResponse(responseCode = "404", description = "Comic not found")
    public ResponseEntity<Comics> getById(@PathVariable String ean) {
        log.info("Request: get comic with EAN {}", ean);

        return service.getById(ean)
                .map(comic -> {
                    log.info("Comic {} found", ean);
                    return ResponseEntity.ok(comic);
                })
                .orElseGet(() -> {
                    log.warn("Comic {} not found", ean);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Operation(summary = "Create a new comic")
    @ApiResponse(responseCode = "201", description = "Comic created")
    public ResponseEntity<Comics> create(@RequestBody Comics comic) {
        log.info("Request: create comic");
        log.debug("Value: {}", comic);
        Comics savedComic = service.create(comic);

        log.info("Comic created with EAN {}", savedComic.getEan());

        return new ResponseEntity<>(savedComic, HttpStatus.CREATED);
    }

    @PutMapping("/{ean}")
    @Operation(summary = "Update an existing comic")
    @ApiResponse(responseCode = "200", description = "Comic updated")
    @ApiResponse(responseCode = "404", description = "Comic not found")
    public ResponseEntity<Comics> update(@PathVariable String ean, @RequestBody Comics comic) {
        log.info("Request: update comic {}", ean);
        log.debug("Value {}", comic);

        return service.update(ean, comic)
                .map(updated -> {
                    log.info("Comic {} updated", ean);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    log.warn("Cannot update: comic {} not found", ean);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{ean}")
    @Operation(summary = "Delete a comic")
    @ApiResponse(responseCode = "204", description = "Comic deleted")
    public ResponseEntity<Void> delete(@PathVariable String ean) {
        log.info("Request: delete comic {}", ean);
        service.delete(ean);
        log.info("Comic {} deleted", ean);
        return ResponseEntity.noContent().build();
    }
}
