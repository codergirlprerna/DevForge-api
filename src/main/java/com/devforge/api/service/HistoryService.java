package com.devforge.api.service;

import com.devforge.api.dto.response.HistoryResponse;
import com.devforge.api.model.ToolHistory;
import com.devforge.api.repository.ToolHistoryRepository;
import com.devforge.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class HistoryService {

    private final ToolHistoryRepository historyRepository;
    private final UserRepository userRepository;

    public Page<HistoryResponse> getHistory(String uid, Pageable pageable) {
        return historyRepository
                .findByUserFirebaseUidOrderByUsedAtDesc(uid, pageable)
                .map(HistoryResponse::from);
    }

    @Transactional
    public void record(String uid, String toolName, String inputSummary) {
        userRepository.findById(uid).ifPresent(user -> {
            historyRepository.save(ToolHistory.builder()
                    .user(user)
                    .toolName(toolName)
                    .inputSummary(inputSummary)
                    .build());
        });
    }

    public long getTodayCount(String uid) {
        return historyRepository.countByUserFirebaseUidAndUsedAtAfter(
                uid, Instant.now().truncatedTo(ChronoUnit.DAYS));
    }

    @Scheduled(cron = "0 0 0 * * *")
    @Transactional
    public void purgeOldHistory() {
        historyRepository.deleteOlderThan(Instant.now().minus(30, ChronoUnit.DAYS));
    }
}
