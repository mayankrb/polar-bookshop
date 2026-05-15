package com.mayank.ecommerce.catalogservice.infrastructure.adapter;

import com.mayank.ecommerce.catalogservice.domain.model.Book;
import com.mayank.ecommerce.catalogservice.domain.repository.BookRepository;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class BookRepositoryAdapter implements BookRepository {
    private static final Map<String, Book> books = new ConcurrentHashMap<>();
    public BookRepositoryAdapter() {}

    @Override
    public Iterable<Book> findAll() {
        return books.values();
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        if(existsByIsbn(isbn)) {
            return Optional.of(books.get(isbn));
        }else{
            return Optional.empty();
        }
    }

    @Override
    public Book save(Book book) {
        books.put(book.isbn(), book);
        return books.get(book.isbn());
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        return books.get(isbn) != null;
    }

    @Override
    public void deleteByIsbn(String isbn) {
        books.remove(isbn);
    }
}
