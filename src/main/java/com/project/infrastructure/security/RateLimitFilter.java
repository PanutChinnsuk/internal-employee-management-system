package com.project.infrastructure.security;

import com.project.infrastructure.IpUtils;
import com.project.infrastructure.service.RateLimitService;
import com.project.core.generichelper.GenericHelper;
import com.project.infrastructure.security.jwttoken.JwtClaimExtractor;
import com.project.infrastructure.security.jwttoken.JwtHelper;
import com.project.infrastructure.security.jwttoken.TokenUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class RateLimitFilter extends OncePerRequestFilter {
    private final RateLimitService rateLimitService;
    private final FilterHelper filterHelper;
    private final JwtHelper jwtHelper;


    public RateLimitFilter(RateLimitService rateLimitService,
                           FilterHelper filterHelper,
                           JwtHelper jwtHelper) {
        this.rateLimitService = rateLimitService;
        this.filterHelper = filterHelper;
        this.jwtHelper = jwtHelper;
    }


    private final String ERR_MSG = "Too many request.";
    private final int TOO_MANY_REQUEST = 429;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {



        String clientIp = IpUtils.getIp(request);
        if (rateLimitService.isReachedRateLimit(clientIp)) {
            filterHelper.setRequestError(response,
                    ERR_MSG, TOO_MANY_REQUEST);
            return;
        }

        String token = jwtHelper.getTokenWithBearer(request,
                "Authorization");
        if (token != null) {
            Claims claims = jwtHelper.getClaim(token);

            String userId = claims.getSubject();
            String tokenUUID = claims.getId();

            if (GenericHelper.isNotNull(userId, tokenUUID)) {
                if (rateLimitService.isReachedRateLimit(userId + "_" + tokenUUID)) {
                    filterHelper.setRequestError(response,
                            ERR_MSG, TOO_MANY_REQUEST);
                    return;
                }
            }
        }





        filterChain.doFilter(request, response);
    }
}
