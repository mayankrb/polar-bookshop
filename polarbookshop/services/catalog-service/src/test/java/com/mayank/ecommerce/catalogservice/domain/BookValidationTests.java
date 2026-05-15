package com.mayank.ecommerce.catalogservice.domain;

import com.mayank.ecommerce.catalogservice.domain.model.Book;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class BookValidationTests {
    public static Validator validator;

    @BeforeAll
    public static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }
    @Test
    void whenAllFieldsAreCorrectThenValidationSucceeds(){
        var book = new Book(
                "1234567890",
                "Testing Book",
                "Testing Author",
                9.90
        );
        Set<ConstraintViolation<Book>> violations = validator.validate(book);
        assertThat(violations).isEmpty();
    }
    @Test
    void whenIsbnDefinedButIncorrectThenValidationFails(){
        var book = new Book(
          "a1928473298475",
          "Testing book",
          "testing author",
          9.90
        );
        Set<ConstraintViolation<Book>> violations = validator.validate(book);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("The ISBN format must be valid");
    }
}
