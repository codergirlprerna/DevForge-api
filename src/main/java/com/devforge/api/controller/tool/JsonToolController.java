package com.devforge.api.controller.tool;

import com.devforge.api.dto.request.JsonFormatRequest;
import com.devforge.api.dto.response.JsonFormatResponse;
import com.devforge.api.service.tool.JsonToolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tools/json")
@RequiredArgsConstructor
public class JsonToolController {
    private final JsonToolService jsonToolService;

    @PostMapping("/format")
    public ResponseEntity<JsonFormatResponse> format(@Valid @RequestBody JsonFormatRequest req) {
        return ResponseEntity.ok(jsonToolService.format(req));
    }
}
