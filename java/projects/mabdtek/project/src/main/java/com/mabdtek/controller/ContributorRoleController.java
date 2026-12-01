package com.mabdtek.controller;

import com.mabdtek.entity.ContributorRole;
import com.mabdtek.service.ContributorRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/contributorroles")
@Tag(name = "ContributorRoles", description = "API for managing contributor roles")
public class ContributorRoleController
{
    private static final Logger log = LoggerFactory.getLogger(ContributorRoleController.class);

    private final ContributorRoleService service;

    public ContributorRoleController(ContributorRoleService service)
    {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all contributor roles")
    public List<ContributorRole> getAll()
    {
        log.info("Request: get all contributor roles");
        List<ContributorRole> list = service.getAll();
        log.debug("ContributorRoles retrieved: {}", list);
        return list;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a contributor role by ID")
    @ApiResponse(responseCode = "200", description = "ContributorRole found")
    @ApiResponse(responseCode = "404", description = "ContributorRole not found")
    public ResponseEntity<ContributorRole> getById(@PathVariable Integer id)
    {
        log.info("Request: get contributor role with id {}", id);
        return service.getById(id)
                .map(role -> {
                    log.info("ContributorRole {} found", id);
                    return ResponseEntity.ok(role);
                })
                .orElseGet(() -> {
                    log.warn("ContributorRole {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Operation(summary = "Create a new contributor role")
    @ApiResponse(responseCode = "201", description = "ContributorRole created")
    public ResponseEntity<ContributorRole> create(@RequestBody ContributorRole contributorRole)
    {
        log.info("Request: create contributor role");
        log.debug("Value: {}", contributorRole);
        ContributorRole result = service.create(contributorRole);
        log.info("ContributorRole created with id {}", result.getId());
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing contributor role")
    @ApiResponse(responseCode = "200", description = "ContributorRole updated")
    @ApiResponse(responseCode = "404", description = "ContributorRole not found")
    public ResponseEntity<ContributorRole> update(@PathVariable Integer id, @RequestBody ContributorRole contributorRole)
    {
        log.info("Request: update contributor role {}", id);
        log.debug("Value: {}", contributorRole);

        return service.update(id, contributorRole)
                .map(updated -> {
                    log.info("ContributorRole {} updated", id);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    log.warn("Cannot update: ContributorRole {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a contributor role")
    @ApiResponse(responseCode = "204", description = "ContributorRole deleted")
    public ResponseEntity<Void> delete(@PathVariable Integer id)
    {
        log.info("Request: delete contributor role {}", id);
        service.delete(id);
        log.info("ContributorRole {} deleted", id);
        return ResponseEntity.noContent().build();
    }
}
