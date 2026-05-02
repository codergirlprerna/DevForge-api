package com.devforge.api.util;

import com.google.firebase.auth.FirebaseToken;
import com.devforge.api.exception.ApiException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {

    private SecurityUtils() {}

    public static FirebaseToken getCurrentToken() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof FirebaseToken token)) {
            throw ApiException.unauthorized("Not authenticated");
        }
        return token;
    }

    public static String getCurrentUid() {
        return getCurrentToken().getUid();
    }
}
