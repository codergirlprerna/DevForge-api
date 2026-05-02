package com.devforge.api.service.tool;

import com.devforge.api.dto.request.PasswordRequest;
import com.devforge.api.dto.response.PasswordResponse;
import com.devforge.api.exception.ApiException;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

@Service
public class PasswordToolService {

    private static final String UPPER   = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER   = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS  = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()_+-=[]{}|;:,.<>?";
    private static final SecureRandom RANDOM = new SecureRandom();

    public PasswordResponse generate(PasswordRequest req) {
        int length = req.getLength() != null ? req.getLength() : 16;
        int count  = req.getCount()  != null ? req.getCount()  : 1;

        if (length < 8 || length > 128) throw ApiException.badRequest("Length must be 8–128");
        if (count  < 1 || count  > 100) throw ApiException.badRequest("Count must be 1–100");

        StringBuilder charset = new StringBuilder();
        if (Boolean.TRUE.equals(req.getUppercase())) charset.append(UPPER);
        if (Boolean.TRUE.equals(req.getLowercase())) charset.append(LOWER);
        if (Boolean.TRUE.equals(req.getNumbers()))   charset.append(DIGITS);
        if (Boolean.TRUE.equals(req.getSymbols()))   charset.append(SYMBOLS);
        if (charset.isEmpty()) charset.append(LOWER).append(DIGITS);

        List<String> passwords = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            passwords.add(buildPassword(charset.toString(), length));
        }

        double entropy = length * (Math.log(charset.length()) / Math.log(2));
        String strength = entropy >= 128 ? "very-strong"
                : entropy >= 80  ? "strong"
                : entropy >= 50  ? "moderate" : "weak";

        return PasswordResponse.builder()
                .passwords(passwords).strength(strength)
                .entropy(Math.round(entropy * 10.0) / 10.0).build();
    }

    private String buildPassword(String charset, int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(charset.charAt(RANDOM.nextInt(charset.length())));
        }
        return sb.toString();
    }
}
