package com.mayank.ecommerce.catalogservice.web.controller;

import com.mayank.ecommerce.catalogservice.application.impl.BookServiceImpl;
import com.mayank.ecommerce.catalogservice.domain.exception.BookNotFoundException;
import com.mayank.ecommerce.catalogservice.domain.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;


import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookController.class)
public class BookControllerMVCTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;



    @Test
    void whenGetBookNotExistingThenShouldReturn404() throws Exception {
        String isbn = "9878732427";
        given(bookService.findByIsbn(isbn))
                .willThrow(BookNotFoundException.class);
        mockMvc.perform(get("/books/"+isbn))
                .andExpect(status().isNotFound());
    }
}
