package com.findmore.training;

import com.findmore.training.error.ErrorResponse;
import com.findmore.training.error.GlobalExceptionHandler;
import com.findmore.training.product.ProductNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class GlobalErrorHandlingTest {
    @Test
    void shouldHaveControllerAdvice() {
        assertNotNull(GlobalExceptionHandler.class.getAnnotation(ControllerAdvice.class));
    }

    @Test
    void errorResponseShouldContainRequiredFields() {
        ErrorResponse response = new ErrorResponse("Product not found", 404, LocalDateTime.now());

        assertEquals("Product not found", response.message());
        assertEquals(404, response.status());
        assertNotNull(response.timestamp());
    }

    @Test
    void productNotFoundExceptionShouldHaveExpectedMessage() {
        assertEquals("Product not found", new ProductNotFoundException(1L).getMessage());
    }
}
