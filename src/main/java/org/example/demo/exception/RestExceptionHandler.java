
package org.example.demo.exception;

import org.example.demo.controller.SzeleromuRestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice(
        assignableTypes = SzeleromuRestController.class
)
public class RestExceptionHandler {

    // Hibás adatbevitel kezelése
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>>
    handleIllegalArgumentException(
            IllegalArgumentException exception,
            HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                exception.getMessage(),
                request
        );
    }

    // Nem létező rekord és egyéb HTTP-hibák kezelése
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>>
    handleResponseStatusException(
            ResponseStatusException exception,
            HttpServletRequest request) {

        return buildErrorResponse(
                exception.getStatusCode(),
                exception.getReason(),
                request
        );
    }

    // Hibás vagy hiányzó JSON kezelése
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>>
    handleHttpMessageNotReadableException(
            HttpMessageNotReadableException exception,
            HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Hibás vagy hiányzó JSON-adatok!",
                request
        );
    }

    // Hibás URL-paraméter kezelése
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>>
    handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException exception,
            HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Érvénytelen azonosító vagy paraméter!",
                request
        );
    }

    // Egységes JSON hibaválasz előállítása
    private ResponseEntity<Map<String, Object>>
    buildErrorResponse(
            HttpStatusCode status,
            String message,
            HttpServletRequest request) {

        Map<String, Object> error = new LinkedHashMap<>();

        error.put("timestamp", LocalDateTime.now().toString());
        error.put("status", status.value());

        HttpStatus httpStatus = HttpStatus.resolve(status.value());

        error.put("error", httpStatus != null
                ? httpStatus.getReasonPhrase()
                : "HTTP Error");

        error.put("message", message);
        error.put("path", request.getRequestURI());

        return ResponseEntity
                .status(status)
                .body(error);
    }
}
