package com.mayank.ecommerce.catalogservice.application.impl;


import com.mayank.ecommerce.catalogservice.domain.exception.BookAlreadyExistsException;
import com.mayank.ecommerce.catalogservice.domain.exception.BookNotFoundException;
import com.mayank.ecommerce.catalogservice.domain.model.Book;
import com.mayank.ecommerce.catalogservice.domain.repository.BookRepository;
import com.mayank.ecommerce.catalogservice.domain.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository){
        this.bookRepository=bookRepository;
    }

    @Override
    public Iterable<Book> getBooks() {
        return this.bookRepository.findAll();
    }

    @Override
    public Book findByIsbn(String isbn) {
        Optional<Book> book=this.bookRepository.findByIsbn(isbn);
        if(book.isPresent())
            return book.get();
        else{
            throw new BookNotFoundException(isbn);
        }
    }

    @Override
    public Book addBookToCatalog(Book book) {
        if(this.bookRepository.existsByIsbn(book.isbn())){
            throw new BookAlreadyExistsException(book.isbn());
        }
        return this.bookRepository.save(book);
    }

    @Override
    public void removeBookFromCatalog(String isbn) {
        if(this.bookRepository.existsByIsbn(isbn)){
            this.bookRepository.deleteByIsbn(isbn);
        }else{
            throw new BookNotFoundException(isbn);
        }
    }

    @Override
    public Book editBookDetails(String isbn, Book book) {

        if(this.bookRepository.existsByIsbn(isbn)){
            return this.bookRepository.save(book);
        }else{
            throw new BookNotFoundException(isbn);
        }
    }
}
