package edu.j2ee.spring_boot_e3.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> handleNotFoundException(
            NotFoundException ex,
            HttpServletRequest req) {
        ErrorResponseDto errorDto
                = ErrorResponseDto.of(ex.getMessage(),
                "NOT_FOUND",
                HttpStatus.NOT_FOUND.value(),
                req.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(errorDto);
    }
} 
