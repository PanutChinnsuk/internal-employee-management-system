package com.project.infrastructure;


import com.project.core.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private final GlobalLogger globalLogger;

    public GlobalExceptionHandler(GlobalLogger globalLogger) {
        this.globalLogger = globalLogger;
    }

    private ResponseEntity<Map<String, Object>> quickResponse(Throwable throwable, HttpStatus httpStatus, HttpServletRequest request) {

        Map<String, Object> body = new HashMap<>();
        body.put("Httpvalue", httpStatus.value());
        body.put("Message", throwable.getLocalizedMessage());
        body.put("Time", java.time.Instant.now().toString());
        body.put("ErrorType", throwable.getClass().getSimpleName());
        body.put("ContextPath", request.getContextPath());
        body.put("RequestUrlPath", request.getRequestURL());
        body.put("RequestUriPath", request.getRequestURI());

        if (throwable instanceof Conflict c) {
            body.put("Conflicted", c.getErr());
        }

        Map<Throwable, Map<String, Object>> logMap = new HashMap<>();
        logMap.put(throwable, body);

        this.globalLogger.globalLog(throwable.getMessage(), logMap, true);

        return ResponseEntity.status(httpStatus).body(body);
    }

    @ExceptionHandler({UsernameNotFoundException.class, NotFound.class})
    public ResponseEntity<Map<String, Object>> handleNotFound(RuntimeException exception, HttpServletRequest request) {
        return quickResponse(exception, HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(Conflict.class)
    public ResponseEntity<Map<String, Object>> handleConflict(Conflict exception, HttpServletRequest request) {
        return quickResponse(exception, HttpStatus.CONFLICT, request);
    }



    @ExceptionHandler({MethodArgumentNotValidException.class,
            ConstraintViolationException.class,
            HttpMessageNotReadableException.class,
            MissingServletRequestParameterException.class,})
    public ResponseEntity<Map<String, Object>> handleClientException(Exception exception, HttpServletRequest request) {
        return quickResponse(exception, HttpStatus.BAD_REQUEST, request);
    }



    @ExceptionHandler(AuthenticationError.class)
    public ResponseEntity<Map<String, Object>> handleAuthenticationError(AuthenticationError exception, HttpServletRequest request) {
        return quickResponse(exception, HttpStatus.UNAUTHORIZED, request);
    }

    @ExceptionHandler({BadCredential.class,
            Forbidden.class,
            TokenError.class,
            IllegalArgumentException.class,
            IllegalStateException.class})
    public ResponseEntity<Map<String, Object>> handleForbiddenHttpError(RuntimeException exception, HttpServletRequest request) {
        return quickResponse(exception, HttpStatus.FORBIDDEN, request);
    }
    @ExceptionHandler({RateLimitExceeded.class,
    BulkOperationExceeded.class})
    public ResponseEntity<Map<String, Object>> handleRateLimit(RuntimeException exception, HttpServletRequest request) {
        return quickResponse(exception, HttpStatus.TOO_MANY_REQUESTS, request);
    }


    @ExceptionHandler(Invalidation.class)
    public ResponseEntity<Map<String, Object>> handleInvalidation(Invalidation exception, HttpServletRequest request) {
        return quickResponse(exception, HttpStatus.NOT_ACCEPTABLE, request);
    }



}
