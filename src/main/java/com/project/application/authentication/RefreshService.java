package com.project.application.authentication;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;

public interface RefreshService {
    Map<String, String> refresh(HttpServletRequest request, String clientIp);

}
