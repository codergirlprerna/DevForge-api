package com.devforge.api.dto.response;

import com.devforge.api.model.Snippet;
import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.List;

@Data @Builder
public class SnippetResponse {
    private Long id;
    private String title;
    private String content;
    private String language;
    private boolean isPublic;
    private String shareToken;
    private List<String> tags;
    private Instant createdAt;
    private Instant updatedAt;

    public static SnippetResponse from(Snippet s) {
        return SnippetResponse.builder()
                .id(s.getId()).title(s.getTitle()).content(s.getContent())
                .language(s.getLanguage()).isPublic(s.isPublic())
                .shareToken(s.getShareToken()).tags(s.getTags())
                .createdAt(s.getCreatedAt()).updatedAt(s.getUpdatedAt()).build();
    }
}
