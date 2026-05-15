package com.mayank.ecommerce.catalogservice.domain.service;

import com.mayank.ecommerce.catalogservice.domain.model.Book;

public interface BookService {
    Iterable<Book> getBooks();
    Book findByIsbn(String isbn);
    Book addBookToCatalog(Book book);
    void removeBookFromCatalog(String isbn);
    Book editBookDetails(String isbn, Book book);
}
