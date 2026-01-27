package com.project.infrastructure.security.jwttoken;

import jakarta.servlet.http.HttpServletRequest;

public final class TokenUtils {
    private TokenUtils() {

    }



    public static String getNonJwtTokenFromHeader(final HttpServletRequest request,
                                            final String headerTarget,
                                            final String startWithValue) {
        String thisHeader = request.getHeader(headerTarget);
        if (thisHeader == null || !thisHeader.startsWith(startWithValue)) {
            return null;
        }


        return thisHeader.substring(7);
    }




}
