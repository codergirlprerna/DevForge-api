package com.devforge.api.controller;

import com.devforge.api.dto.response.HistoryResponse;
import com.devforge.api.service.HistoryService;
import com.devforge.api.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/v1/history")
@RequiredArgsConstructor
public class HistoryController {

    private final HistoryService historyService;

    @GetMapping
    public ResponseEntity<Page<HistoryResponse>> getHistory(
            @PageableDefault(size = 30) Pageable pageable) {
        return ResponseEntity.ok(historyService.getHistory(SecurityUtils.getCurrentUid(), pageable));
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        String uid = SecurityUtils.getCurrentUid();
        return ResponseEntity.ok(Map.of("today", historyService.getTodayCount(uid)));
    }
}
