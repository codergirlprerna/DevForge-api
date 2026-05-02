package com.devforge.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CollectionRequest {
    @NotBlank @Size(max = 200) private String name;
    @Size(max = 500) private String description;
}
