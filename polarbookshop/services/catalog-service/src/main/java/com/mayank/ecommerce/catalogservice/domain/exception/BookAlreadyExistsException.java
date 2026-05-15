package com.mayank.ecommerce.catalogservice.domain.exception;

public class BookAlreadyExistsException extends RuntimeException{
    public BookAlreadyExistsException() {
    }
    public BookAlreadyExistsException(String isbn) {
        super("Book with ISBN " + isbn + " already exists");
    }
}
