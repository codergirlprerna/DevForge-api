package com.devforge.api.dto.response;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class JsonFormatResponse {
    private String output;
    private boolean valid;
    private long lines;
}
