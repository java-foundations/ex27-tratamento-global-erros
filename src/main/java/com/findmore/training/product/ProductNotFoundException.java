package com.findmore.training.product;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        // TODO: a mensagem deve ser exatamente "Product not found".
        super("");
    }
}
