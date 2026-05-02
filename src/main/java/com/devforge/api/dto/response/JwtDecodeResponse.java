package com.devforge.api.dto.response;

import lombok.Builder;
import lombok.Data;
import java.util.Map;

@Data @Builder
public class JwtDecodeResponse {
    private Map<String, Object> header;
    private Map<String, Object> payload;
    private boolean expired;
    private String expiresIn;
}
