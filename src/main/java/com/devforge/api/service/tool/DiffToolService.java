package com.devforge.api.service.tool;

import com.devforge.api.dto.request.DiffRequest;
import com.devforge.api.dto.response.DiffResponse;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class DiffToolService {

    public DiffResponse diff(DiffRequest req) {
        String[] original = req.getOriginal().split("\n", -1);
        String[] modified = req.getModified().split("\n", -1);

        List<DiffResponse.Hunk> hunks = new ArrayList<>();
        int additions = 0, deletions = 0;

        int maxLen = Math.max(original.length, modified.length);
        for (int i = 0; i < maxLen; i++) {
            String orig = i < original.length ? original[i] : null;
            String mod  = i < modified.length ? modified[i] : null;

            if (orig == null) {
                hunks.add(new DiffResponse.Hunk("add", i + 1, mod));
                additions++;
            } else if (mod == null) {
                hunks.add(new DiffResponse.Hunk("remove", i + 1, orig));
                deletions++;
            } else if (!orig.equals(mod)) {
                hunks.add(new DiffResponse.Hunk("remove", i + 1, orig));
                hunks.add(new DiffResponse.Hunk("add", i + 1, mod));
                deletions++; additions++;
            }
        }

        return DiffResponse.builder()
                .changes(additions + deletions)
                .additions(additions).deletions(deletions)
                .hunks(hunks).build();
    }
}
