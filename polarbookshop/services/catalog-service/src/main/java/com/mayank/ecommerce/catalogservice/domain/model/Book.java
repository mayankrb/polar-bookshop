package com.mayank.ecommerce.catalogservice.domain.model;

import jakarta.validation.constraints.*;


public record Book(

        @NotBlank(message = "ISBN must be defined")
        @Pattern(
                regexp = "^([0-9]{10}|[0-9]{13}|[0-9]{3}-[0-9]{10})$",
                message = "The ISBN format must be valid"
        )
        String isbn,

        @NotBlank(message = "Title must be defined")
        @Size(min = 2, max = 200,
                message = "Title must be between 2 and 200 characters")
        String title,

        @NotBlank(message = "Author must be defined")
        @Size(min = 2, max = 100,
                message = "Author name must be between 2 and 100 characters")
        String author,

        @NotNull(message = "Price must be defined")
        @Positive(message = "Price must be greater than 0")
        @DecimalMin(
                value = "0.01",
                inclusive = true,
                message = "Price must be at least 0.01"
        )
        Double price

) {
}
