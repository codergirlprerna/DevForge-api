package com.devforge.api.controller;

import com.devforge.api.dto.request.CollectionRequest;
import com.devforge.api.dto.response.CollectionResponse;
import com.devforge.api.service.CollectionService;
import com.devforge.api.util.SecurityUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/v1/collections")
@RequiredArgsConstructor
public class CollectionController {

    private final CollectionService collectionService;

    @GetMapping
    public ResponseEntity<List<CollectionResponse>> getAll() {
        return ResponseEntity.ok(collectionService.getAll(SecurityUtils.getCurrentUid()));
    }

    @PostMapping
    public ResponseEntity<CollectionResponse> create(@Valid @RequestBody CollectionRequest req) {
        return ResponseEntity.ok(collectionService.create(SecurityUtils.getCurrentUid(), req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CollectionResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody CollectionRequest req) {
        return ResponseEntity.ok(collectionService.update(SecurityUtils.getCurrentUid(), id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        collectionService.delete(SecurityUtils.getCurrentUid(), id);
        return ResponseEntity.noContent().build();
    }
}
