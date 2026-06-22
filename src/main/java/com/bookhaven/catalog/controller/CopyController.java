package com.bookhaven.catalog.controller;

import com.bookhaven.catalog.dto.CopyDTO;
import com.bookhaven.catalog.dto.CreateCopyRequest;
import com.bookhaven.catalog.service.CopyService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/copies")
public class CopyController {

    private final CopyService copyService;

    public CopyController(CopyService copyService) {
        this.copyService = copyService;
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping
    public ResponseEntity<CopyDTO> addCopy(
            @Valid @RequestBody CreateCopyRequest request) {
        CopyDTO created = copyService.addCopy(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PreAuthorize("hasRole('STAFF')")
    @PatchMapping("/{id}")
    public ResponseEntity<CopyDTO> updateCopy(
            @PathVariable Long id,
            @Valid @RequestBody CopyDTO dto) {
        CopyDTO updated = copyService.updateCopy(id, dto);
        return ResponseEntity.ok(updated);
    }

    @PreAuthorize("hasRole('STAFF')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCopy(@PathVariable Long id) {
        copyService.deleteCopy(id);
        return ResponseEntity.noContent().build();
    }
}
