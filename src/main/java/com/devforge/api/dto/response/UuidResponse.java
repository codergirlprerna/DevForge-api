package com.devforge.api.dto.response;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data @Builder
public class UuidResponse {
    private List<String> uuids;
    private String version;
    private int count;
}
