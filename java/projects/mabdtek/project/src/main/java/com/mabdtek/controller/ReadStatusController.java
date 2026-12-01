package com.mabdtek.controller;

import com.mabdtek.entity.ReadStatus;
import com.mabdtek.service.ReadStatusService;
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
@RequestMapping("/api/readstatus")
@Tag(name = "ReadStatus", description = "API for managing read statuses")
public class ReadStatusController
{
    private static final Logger log = LoggerFactory.getLogger(ReadStatusController.class);

    private final ReadStatusService service;

    public ReadStatusController(ReadStatusService service)
    {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all read statuses")
    public List<ReadStatus> getAll()
    {
        log.info("Request: get all read statuses");
        List<ReadStatus> list = service.getAll();
        log.debug("ReadStatuses retrieved: {}", list);
        return list;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a read status by ID")
    @ApiResponse(responseCode = "200", description = "ReadStatus found")
    @ApiResponse(responseCode = "404", description = "ReadStatus not found")
    public ResponseEntity<ReadStatus> getById(@PathVariable Integer id)
    {
        log.info("Request: get read status with id {}", id);
        return service.getById(id)
                .map(rs -> {
                    log.info("ReadStatus {} found", id);
                    return ResponseEntity.ok(rs);
                })
                .orElseGet(() -> {
                    log.warn("ReadStatus {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Operation(summary = "Create a new read status")
    @ApiResponse(responseCode = "201", description = "ReadStatus created")
    public ResponseEntity<ReadStatus> create(@RequestBody ReadStatus readStatus)
    {
        log.info("Request: create read status");
        log.debug("Value: {}", readStatus);
        ReadStatus result = service.create(readStatus);
        log.info("ReadStatus created with id {}", result.getId());
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing read status")
    @ApiResponse(responseCode = "200", description = "ReadStatus updated")
    @ApiResponse(responseCode = "404", description = "ReadStatus not found")
    public ResponseEntity<ReadStatus> update(@PathVariable Integer id, @RequestBody ReadStatus readStatus)
    {
        log.info("Request: update read status {}", id);
        log.debug("Value: {}", readStatus);

        return service.update(id, readStatus)
                .map(updated -> {
                    log.info("ReadStatus {} updated", id);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    log.warn("Cannot update: ReadStatus {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a read status")
    @ApiResponse(responseCode = "204", description = "ReadStatus deleted")
    public ResponseEntity<Void> delete(@PathVariable Integer id)
    {
        log.info("Request: delete read status {}", id);
        service.delete(id);
        log.info("ReadStatus {} deleted", id);
        return ResponseEntity.noContent().build();
    }
}
