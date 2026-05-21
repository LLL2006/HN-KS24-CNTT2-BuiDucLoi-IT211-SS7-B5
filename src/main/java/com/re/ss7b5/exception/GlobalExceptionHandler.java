package com.re.ss7b5.exception;

import com.re.ss7b5.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HighRiskException.class)
    public ResponseEntity<ErrorResponse> handleHighRisk(HighRiskException e) {
        return new ResponseEntity<>(
                new ErrorResponse(400, e.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(InvalidAddressException.class)
    public ResponseEntity<ErrorResponse> handleInvalidAddress(InvalidAddressException e) {
        return new ResponseEntity<>(
                new ErrorResponse(400, e.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException e) {
        return new ResponseEntity<>(
                new ErrorResponse(400, e.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }
}
