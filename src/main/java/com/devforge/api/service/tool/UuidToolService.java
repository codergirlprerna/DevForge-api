package com.devforge.api.service.tool;

import com.devforge.api.dto.request.UuidRequest;
import com.devforge.api.dto.response.UuidResponse;
import com.devforge.api.exception.ApiException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UuidToolService {

    public UuidResponse generate(UuidRequest req) {
        int count = req.getCount() != null ? req.getCount() : 1;
        if (count < 1 || count > 1000) throw ApiException.badRequest("Count must be between 1 and 1000");

        String version = req.getVersion() != null ? req.getVersion() : "v4";
        if (!version.equals("v4")) throw ApiException.badRequest("Only v4 is supported currently");

        List<String> uuids = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            uuids.add(UUID.randomUUID().toString());
        }
        return UuidResponse.builder().uuids(uuids).version(version).count(count).build();
    }
}
