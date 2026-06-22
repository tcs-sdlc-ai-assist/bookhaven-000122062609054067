package com.bookhaven.catalog.service;

import com.bookhaven.catalog.dto.BookDTO;
import com.bookhaven.catalog.dto.CreateBookRequest;

import java.util.List;

public interface BookService {

    BookDTO createBook(CreateBookRequest request);

    BookDTO updateBook(Long id, CreateBookRequest request);

    void deleteBook(Long id);

    List<BookDTO> searchBooks(String query);

    BookDTO getBookById(Long id);
}
