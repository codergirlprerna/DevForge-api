package com.devforge.api.controller;

import com.devforge.api.model.User;
import com.devforge.api.service.AuthService;
import com.devforge.api.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/sync")
    public ResponseEntity<User> sync() {
        User user = authService.syncUser(SecurityUtils.getCurrentToken());
        return ResponseEntity.ok(user);
    }
}
