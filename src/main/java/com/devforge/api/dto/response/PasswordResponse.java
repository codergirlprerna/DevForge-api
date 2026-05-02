package com.devforge.api.dto.response;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data @Builder
public class PasswordResponse {
    private List<String> passwords;
    private String strength;
    private double entropy;
}
