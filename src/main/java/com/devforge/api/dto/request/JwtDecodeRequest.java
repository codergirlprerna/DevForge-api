package com.devforge.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class JwtDecodeRequest {
    @NotBlank private String token;
}
