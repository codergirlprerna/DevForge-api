package com.devforge.api.dto.response;

import com.devforge.api.model.Collection;
import lombok.Builder;
import lombok.Data;
import java.time.Instant;

@Data @Builder
public class CollectionResponse {
    private Long id;
    private String name;
    private String description;
    private int snippetCount;
    private Instant createdAt;
    private Instant updatedAt;

    public static CollectionResponse from(Collection c) {
        return CollectionResponse.builder()
                .id(c.getId()).name(c.getName()).description(c.getDescription())
                .snippetCount(c.getSnippets().size())
                .createdAt(c.getCreatedAt()).updatedAt(c.getUpdatedAt()).build();
    }
}
