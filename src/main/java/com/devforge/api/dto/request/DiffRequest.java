package com.devforge.api.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DiffRequest {
    @NotNull private String original;
    @NotNull private String modified;
}
