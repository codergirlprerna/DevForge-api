package com.devforge.api.controller.tool;

import com.devforge.api.dto.request.JwtDecodeRequest;
import com.devforge.api.dto.response.JwtDecodeResponse;
import com.devforge.api.service.tool.JwtToolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tools/jwt")
@RequiredArgsConstructor
public class JwtToolController {
    private final JwtToolService jwtToolService;

    @PostMapping("/decode")
    public ResponseEntity<JwtDecodeResponse> decode(@Valid @RequestBody JwtDecodeRequest req) {
        return ResponseEntity.ok(jwtToolService.decode(req));
    }
}
