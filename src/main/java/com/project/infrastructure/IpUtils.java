package com.project.infrastructure;

import jakarta.servlet.http.HttpServletRequest;

public final class IpUtils {


    public static final String getIp(final HttpServletRequest request) {
        String header = request.getHeader("X-Forwarded-For");
        if (header != null && !header.isBlank()) {
            return header.split(",")[0].trim();
        }

        return request.getRemoteAddr();
    }
}
