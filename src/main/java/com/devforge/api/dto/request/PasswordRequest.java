package com.devforge.api.dto.request;

import lombok.Data;

@Data
public class PasswordRequest {
    private Integer length = 16;
    private Boolean uppercase = true;
    private Boolean lowercase = true;
    private Boolean numbers = true;
    private Boolean symbols = false;
    private Integer count = 1;
}
