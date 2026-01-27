package com.project.infrastructure.security;

import com.project.infrastructure.GlobalLogger;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class FilterHelper {
    private final GlobalLogger globalLogger;

    public FilterHelper(GlobalLogger globalLogger) {
        this.globalLogger = globalLogger;
    }

    public void setRequestError(final HttpServletResponse response,
                                final String msg,
                                final int statusValue) throws IOException {
        this.globalLogger.globalLog("HttpRequestError: " + msg, response, true);
        response.reset();
        response.setStatus(statusValue);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\":\"" + msg + "\"}");


    }


}
