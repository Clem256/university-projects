package com.mabdtek.controller;

import com.mabdtek.entity.ComicsContributorRole;
import com.mabdtek.service.ComicsContributorRoleService;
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
@RequestMapping("/api/comicscontributorroles")
@Tag(name = "ComicsContributorRoles", description = "API for managing comics-contributorRole associations")
public class ComicsContributorRoleController
{
    private static final Logger log = LoggerFactory.getLogger(ComicsContributorRoleController.class);

    private final ComicsContributorRoleService service;

    public ComicsContributorRoleController(ComicsContributorRoleService service)
    {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all comics-contributorRole associations")
    public List<ComicsContributorRole> getAll()
    {
        log.info("Request: get all comicsContributorRoles");
        List<ComicsContributorRole> list = service.getAll();
        log.debug("ComicsContributorRoles retrieved: {}", list);
        return list;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a comics-contributorRole association by ID")
    @ApiResponse(responseCode = "200", description = "ComicsContributorRole found")
    @ApiResponse(responseCode = "404", description = "ComicsContributorRole not found")
    public ResponseEntity<ComicsContributorRole> getById(@PathVariable Integer id)
    {
        log.info("Request: get comicsContributorRole with id {}", id);
        return service.getById(id)
                .map(ccr -> {
                    log.info("ComicsContributorRole {} found", id);
                    return ResponseEntity.ok(ccr);
                })
                .orElseGet(() -> {
                    log.warn("ComicsContributorRole {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @GetMapping("/comics/{comicsEan}")
    @Operation(summary = "Get all contributorRole associations for a given comics EAN")
    @ApiResponse(responseCode = "200", description = "ComicsContributorRoles found")
    @ApiResponse(responseCode = "404", description = "No comicsContributorRoles found")
    public ResponseEntity<List<ComicsContributorRole>> getByComics(@PathVariable String comicsEan)
    {
        log.info("Request: get comicsContributorRoles for comics EAN {}", comicsEan);
        List<ComicsContributorRole> list = service.getByComicsEan(comicsEan);
        if (list.isEmpty())
        {
            log.warn("No ComicsContributorRoles found for comics {}", comicsEan);
            return ResponseEntity.notFound().build();
        }
        log.info("Found {} contributorRole associations for comics {}", list.size(), comicsEan);
        log.debug("ComicsContributorRoles: {}", list);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/contributorrole/{contributorRoleId}")
    @Operation(summary = "Get all comics associations for a given contributorRole ID")
    @ApiResponse(responseCode = "200", description = "ComicsContributorRoles found")
    @ApiResponse(responseCode = "404", description = "No comicsContributorRoles found")
    public ResponseEntity<List<ComicsContributorRole>> getByContributorRole(@PathVariable Integer contributorRoleId)
    {
        log.info("Request: get comicsContributorRoles for contributorRole id {}", contributorRoleId);
        List<ComicsContributorRole> list = service.getByContributorRoleId(contributorRoleId);
        if (list.isEmpty())
        {
            log.warn("No ComicsContributorRoles found for contributorRole {}", contributorRoleId);
            return ResponseEntity.notFound().build();
        }
        log.info("Found {} comics for contributorRole {}", list.size(), contributorRoleId);
        log.debug("ComicsContributorRoles: {}", list);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/comics/{comicsEan}/contributorrole/{contributorRoleId}")
    @Operation(summary = "Get comicsContributorRole by comics EAN and contributorRole ID")
    @ApiResponse(responseCode = "200", description = "ComicsContributorRole found")
    @ApiResponse(responseCode = "404", description = "ComicsContributorRole not found")
    public ResponseEntity<ComicsContributorRole> getByComicsAndContributorRole(
            @PathVariable String comicsEan,
            @PathVariable Integer contributorRoleId) {
        log.info("Request: get comicsContributorRole for comics {} and contributorRole {}", comicsEan, contributorRoleId);
        return service.getByComicsEanAndContributorRoleId(comicsEan, contributorRoleId)
                .map(ccr -> {
                    log.info("ComicsContributorRole found for comics {} and contributorRole {}", comicsEan, contributorRoleId);
                    return ResponseEntity.ok(ccr);
                })
                .orElseGet(() -> {
                    log.warn("ComicsContributorRole not found for comics {} and contributorRole {}", comicsEan, contributorRoleId);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Operation(summary = "Create a new comics-contributorRole association")
    @ApiResponse(responseCode = "201", description = "ComicsContributorRole created")
    public ResponseEntity<ComicsContributorRole> create(@RequestBody ComicsContributorRole entity)
    {
        log.info("Request: create comicsContributorRole");
        log.debug("Value: {}", entity);
        ComicsContributorRole result = service.create(entity);
        log.info("ComicsContributorRole created with id {}", result.getId());
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing comics-contributorRole association")
    @ApiResponse(responseCode = "200", description = "ComicsContributorRole updated")
    @ApiResponse(responseCode = "404", description = "ComicsContributorRole not found")
    public ResponseEntity<ComicsContributorRole> update(@PathVariable Integer id, @RequestBody ComicsContributorRole entity)
    {
        log.info("Request: update comicsContributorRole {}", id);
        log.debug("Value: {}", entity);
        return service.update(id, entity)
                .map(updated -> {
                    log.info("ComicsContributorRole {} updated", id);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    log.warn("Cannot update: ComicsContributorRole {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a comics-contributorRole association")
    @ApiResponse(responseCode = "204", description = "ComicsContributorRole deleted")
    public ResponseEntity<Void> delete(@PathVariable Integer id)
    {
        log.info("Request: delete comicsContributorRole {}", id);
        service.delete(id);
        log.info("ComicsContributorRole {} deleted", id);
        return ResponseEntity.noContent().build();
    }
}
