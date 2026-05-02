package com.devforge.api.controller.tool;

import com.devforge.api.dto.request.PasswordRequest;
import com.devforge.api.dto.response.PasswordResponse;
import com.devforge.api.service.tool.PasswordToolService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tools/password")
@RequiredArgsConstructor
public class PasswordToolController {
    private final PasswordToolService passwordToolService;

    @PostMapping("/generate")
    public ResponseEntity<PasswordResponse> generate(@RequestBody(required = false) PasswordRequest req) {
        return ResponseEntity.ok(passwordToolService.generate(req != null ? req : new PasswordRequest()));
    }
}
