package com.devforge.api.dto.request;

import lombok.Data;

@Data
public class UuidRequest {
    private String version = "v4";
    private Integer count = 1;
}
