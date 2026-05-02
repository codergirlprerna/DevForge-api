package com.devforge.api.dto.response;

import com.devforge.api.model.ToolHistory;
import lombok.Builder;
import lombok.Data;
import java.time.Instant;

@Data @Builder
public class HistoryResponse {
    private Long id;
    private String toolName;
    private String inputSummary;
    private Instant usedAt;

    public static HistoryResponse from(ToolHistory h) {
        return HistoryResponse.builder()
                .id(h.getId()).toolName(h.getToolName())
                .inputSummary(h.getInputSummary()).usedAt(h.getUsedAt()).build();
    }
}
