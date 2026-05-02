package com.devforge.api.controller.tool;

import com.devforge.api.dto.request.UuidRequest;
import com.devforge.api.dto.response.UuidResponse;
import com.devforge.api.service.tool.UuidToolService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tools/uuid")
@RequiredArgsConstructor
public class UuidToolController {
    private final UuidToolService uuidToolService;

    @PostMapping("/generate")
    public ResponseEntity<UuidResponse> generate(@RequestBody(required = false) UuidRequest req) {
        return ResponseEntity.ok(uuidToolService.generate(req != null ? req : new UuidRequest()));
    }
}
