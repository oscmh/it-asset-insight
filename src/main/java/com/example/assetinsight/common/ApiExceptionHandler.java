package com.example.assetinsight.common;

import com.example.assetinsight.assistant.CopilotNotConfiguredException;
import com.example.assetinsight.assistant.CopilotUnavailableException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(NotFoundException.class) ProblemDetail notFound(NotFoundException ex) { return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage()); }
    @ExceptionHandler({ConflictException.class, DataIntegrityViolationException.class}) ProblemDetail conflict(Exception ex) { return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex instanceof ConflictException ? ex.getMessage() : "A unique value already exists"); }
    @ExceptionHandler(MethodArgumentNotValidException.class) ProblemDetail invalid(MethodArgumentNotValidException ex) {
        String details = ex.getBindingResult().getFieldErrors().stream().map(e -> e.getField() + ": " + e.getDefaultMessage()).collect(Collectors.joining("; "));
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, details);
    }
    @ExceptionHandler(CopilotNotConfiguredException.class) ProblemDetail aiNotConfigured(CopilotNotConfiguredException ex) { return ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE, "AI assistant is not connected yet. Configure the Copilot Studio endpoint."); }
    @ExceptionHandler(CopilotUnavailableException.class) ProblemDetail aiUnavailable(CopilotUnavailableException ex) { return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_GATEWAY, "The AI assistant is temporarily unavailable. Please try again or consult the asset records directly."); }
}
