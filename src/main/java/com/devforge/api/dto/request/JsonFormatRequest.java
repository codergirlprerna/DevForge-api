package com.devforge.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class JsonFormatRequest {
    @NotBlank private String input;
    private Integer indent = 2;
}
