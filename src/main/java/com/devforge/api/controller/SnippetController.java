package com.devforge.api.controller;

import com.devforge.api.dto.request.SnippetRequest;
import com.devforge.api.dto.response.SnippetResponse;
import com.devforge.api.service.SnippetService;
import com.devforge.api.util.SecurityUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/snippets")
@RequiredArgsConstructor
public class SnippetController {

    private final SnippetService snippetService;

    @GetMapping
    public ResponseEntity<Page<SnippetResponse>> getAll(
            @RequestParam(required = false) String q,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(snippetService.getAll(SecurityUtils.getCurrentUid(), q, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SnippetResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(snippetService.getById(SecurityUtils.getCurrentUid(), id));
    }

    @GetMapping("/shared/{token}")
    public ResponseEntity<SnippetResponse> getShared(@PathVariable String token) {
        return ResponseEntity.ok(snippetService.getByShareToken(token));
    }

    @PostMapping
    public ResponseEntity<SnippetResponse> create(@Valid @RequestBody SnippetRequest req) {
        return ResponseEntity.ok(snippetService.create(SecurityUtils.getCurrentUid(), req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SnippetResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody SnippetRequest req) {
        return ResponseEntity.ok(snippetService.update(SecurityUtils.getCurrentUid(), id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        snippetService.delete(SecurityUtils.getCurrentUid(), id);
        return ResponseEntity.noContent().build();
    }
}
