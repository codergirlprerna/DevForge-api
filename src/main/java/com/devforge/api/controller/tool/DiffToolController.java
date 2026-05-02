package com.devforge.api.controller.tool;

import com.devforge.api.dto.request.DiffRequest;
import com.devforge.api.dto.response.DiffResponse;
import com.devforge.api.service.tool.DiffToolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tools/diff")
@RequiredArgsConstructor
public class DiffToolController {
    private final DiffToolService diffToolService;

    @PostMapping
    public ResponseEntity<DiffResponse> diff(@Valid @RequestBody DiffRequest req) {
        return ResponseEntity.ok(diffToolService.diff(req));
    }
}
