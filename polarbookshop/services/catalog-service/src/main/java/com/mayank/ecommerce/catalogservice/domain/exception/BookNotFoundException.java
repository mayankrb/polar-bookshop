package com.mayank.ecommerce.catalogservice.domain.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String isbn) {
        super("Book with isbn: " + isbn+" not found");
    }
}
