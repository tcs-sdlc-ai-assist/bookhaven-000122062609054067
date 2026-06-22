package com.bookhaven.catalog.service;

import com.bookhaven.catalog.dto.BookDTO;
import com.bookhaven.catalog.dto.CopyDTO;
import com.bookhaven.catalog.dto.CreateBookRequest;
import com.bookhaven.catalog.entity.Book;
import com.bookhaven.catalog.entity.Copy;
import com.bookhaven.catalog.entity.CopyStatus;
import com.bookhaven.catalog.repository.BookRepository;
import com.bookhaven.catalog.repository.CopyRepository;
import com.bookhaven.exception.ConflictException;
import com.bookhaven.exception.NotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final CopyRepository copyRepository;

    public BookServiceImpl(BookRepository bookRepository, CopyRepository copyRepository) {
        this.bookRepository = bookRepository;
        this.copyRepository = copyRepository;
    }

    @Override
    public BookDTO createBook(CreateBookRequest request) {
        bookRepository.findByIsbn(request.isbn()).ifPresent(existing -> {
            throw new ConflictException("A book with ISBN '" + request.isbn() + "' already exists");
        });

        Book book = new Book(request.isbn(), request.title(), request.author(), request.year());
        Book saved = bookRepository.save(book);
        return toDTO(saved);
    }

    @Override
    public BookDTO updateBook(Long id, CreateBookRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));

        book.setIsbn(request.isbn());
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setYear(request.year());

        Book saved = bookRepository.save(book);
        return toDTO(saved);
    }

    @Override
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));

        boolean hasActiveCopies = book.getCopies().stream()
                .anyMatch(copy -> copy.getStatus() == CopyStatus.ON_LOAN
                        || copy.getStatus() == CopyStatus.RESERVED);

        if (hasActiveCopies) {
            throw new ConflictException("Cannot delete book with copies that are on loan or reserved");
        }

        bookRepository.delete(book);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookDTO> searchBooks(String query) {
        List<Book> books = bookRepository
                .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrIsbnContainingIgnoreCase(
                        query, query, query);
        return books.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public BookDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));
        return toDTO(book);
    }

    private BookDTO toDTO(Book book) {
        List<CopyDTO> copies = book.getCopies().stream()
                .map(copy -> new CopyDTO(copy.getId(), copy.getBarcode(), copy.getStatus().name()))
                .collect(Collectors.toList());

        return new BookDTO(
                book.getId(),
                book.getIsbn(),
                book.getTitle(),
                book.getAuthor(),
                book.getYear(),
                copies
        );
    }
}
