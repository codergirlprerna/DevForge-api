package com.devforge.api.service.tool;

import com.devforge.api.dto.request.JwtDecodeRequest;
import com.devforge.api.dto.response.JwtDecodeResponse;
import com.devforge.api.exception.ApiException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class JwtToolService {

    private final ObjectMapper objectMapper;

    public JwtDecodeResponse decode(JwtDecodeRequest req) {
        String[] parts = req.getToken().split("\\.");
        if (parts.length < 2) throw ApiException.badRequest("Invalid JWT format");

        try {
            Map<String, Object> header  = parseBase64Json(parts[0]);
            Map<String, Object> payload = parseBase64Json(parts[1]);

            Long exp = payload.get("exp") instanceof Number n ? n.longValue() : null;
            boolean expired = exp != null && Instant.now().getEpochSecond() > exp;
            String expiresIn = null;
            if (exp != null && !expired) {
                long diff = exp - Instant.now().getEpochSecond();
                expiresIn = diff / 3600 + "h " + (diff % 3600) / 60 + "m";
            }

            return JwtDecodeResponse.builder()
                    .header(header).payload(payload)
                    .expired(expired).expiresIn(expiresIn).build();
        } catch (Exception e) {
            throw ApiException.badRequest("Could not decode JWT: " + e.getMessage());
        }
    }

    private Map<String, Object> parseBase64Json(String part) throws Exception {
        byte[] decoded = Base64.getUrlDecoder().decode(padBase64(part));
        return objectMapper.readValue(new String(decoded, StandardCharsets.UTF_8),
                new TypeReference<>() {});
    }

    private String padBase64(String s) {
        return s + "=".repeat((4 - s.length() % 4) % 4);
    }
}
