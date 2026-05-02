package com.devforge.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data @Builder
public class DiffResponse {
    private int changes;
    private int additions;
    private int deletions;
    private List<Hunk> hunks;

    @Data @AllArgsConstructor @NoArgsConstructor
    public static class Hunk {
        private String type;
        private int line;
        private String content;
    }
}
