package com.findmore.training.error;

import com.findmore.training.product.ProductNotFoundException;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

// TODO: adicionar @ControllerAdvice e @ExceptionHandler.
public class GlobalExceptionHandler {
    public ResponseEntity<ErrorResponse> handleProductNotFound(ProductNotFoundException ex) {
        return ResponseEntity.status(404)
                .body(new ErrorResponse(ex.getMessage(), 404, LocalDateTime.now()));
    }
}
