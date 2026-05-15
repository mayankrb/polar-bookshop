package com.mayank.ecommerce.catalogservice.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
public class BookEntity {
    @Id
    private String bookId;

    @Column(unique = true)
    private String isbn;
    private String title;
    private String author;
    private Double price;
}
