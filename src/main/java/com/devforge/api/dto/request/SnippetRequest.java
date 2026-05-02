package com.devforge.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class SnippetRequest {
    @NotBlank @Size(max = 200) private String title;
    @NotBlank private String content;
    @NotBlank @Size(max = 50) private String language;
    private boolean isPublic = false;
    private List<String> tags = new ArrayList<>();
}
