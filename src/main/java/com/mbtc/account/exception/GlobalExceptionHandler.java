package com.mbtc.account.exception;

import com.mbtc.account.dto.Response;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Response> handleValidation(MethodArgumentNotValidException ex) {

        String msg = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .findFirst()
                .orElse("Invalid request");

        Response r = new Response();
        r.setTransactionStatusCode(400);
        r.setTransactionStatusDescription(msg);

        return ResponseEntity.badRequest().body(r);
    }

    @ExceptionHandler(ChangeSetPersister.NotFoundException.class)
    public ResponseEntity<Response> handleNotFound(ChangeSetPersister.NotFoundException ex) {

        Response r = new Response();
        r.setTransactionStatusCode(401);
        r.setTransactionStatusDescription(ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(r);
    }
}
