package com.devforge.api.service.tool;

import com.devforge.api.dto.request.JsonFormatRequest;
import com.devforge.api.dto.response.JsonFormatResponse;
import com.devforge.api.exception.ApiException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JsonToolService {

    private final ObjectMapper objectMapper;

    public JsonFormatResponse format(JsonFormatRequest req) {
        try {
            ObjectMapper mapper = objectMapper.copy()
                    .enable(SerializationFeature.INDENT_OUTPUT);
            Object parsed = mapper.readValue(req.getInput(), Object.class);
            String output = mapper.writeValueAsString(parsed);
            long lines = output.lines().count();
            return JsonFormatResponse.builder()
                    .output(output).valid(true).lines(lines).build();
        } catch (JsonProcessingException e) {
            throw ApiException.badRequest("Invalid JSON: " + e.getOriginalMessage());
        }
    }
}
