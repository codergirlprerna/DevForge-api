package com.devforge.api.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.Map;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {
    private boolean error;
    private String code;
    private String message;
    private int status;
    private Instant timestamp;
    private Map<String, String> fields;

    public static ErrorResponse of(int status, String code, String message) {
        return ErrorResponse.builder()
                .error(true).status(status).code(code)
                .message(message).timestamp(Instant.now()).build();
    }
}
