package com.bookhaven.catalog.controller;

import com.bookhaven.catalog.dto.BookDTO;
import com.bookhaven.catalog.dto.CreateBookRequest;
import com.bookhaven.catalog.dto.CreateCopyRequest;
import com.bookhaven.catalog.service.BookService;
import com.bookhaven.catalog.service.CopyService;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CatalogViewController {

    private final BookService bookService;
    private final CopyService copyService;

    public CatalogViewController(BookService bookService, CopyService copyService) {
        this.bookService = bookService;
        this.copyService = copyService;
    }

    @GetMapping("/catalog")
    public String listBooks(@RequestParam(required = false) String q, Model model) {
        String query = (q == null || q.isBlank()) ? "" : q;
        List<BookDTO> books = bookService.searchBooks(query);
        model.addAttribute("books", books);
        model.addAttribute("q", q);
        return "catalog/list";
    }

    @GetMapping("/catalog/{id}")
    public String bookDetail(@PathVariable Long id, Model model) {
        BookDTO book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "catalog/detail";
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/catalog/new")
    public String newBookForm(Model model) {
        model.addAttribute("book", new CreateBookRequest("", "", "", 0));
        return "catalog/form";
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/catalog/save")
    public String saveBook(@Valid CreateBookRequest book, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("book", book);
            return "catalog/form";
        }
        bookService.createBook(book);
        return "redirect:/catalog";
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/catalog/{id}/edit")
    public String editBookForm(@PathVariable Long id, Model model) {
        BookDTO existing = bookService.getBookById(id);
        CreateBookRequest book = new CreateBookRequest(
                existing.isbn(), existing.title(), existing.author(), existing.year());
        model.addAttribute("book", book);
        model.addAttribute("bookId", id);
        return "catalog/form";
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/catalog/{id}/edit")
    public String updateBook(@PathVariable Long id,
                             @Valid CreateBookRequest book,
                             BindingResult result,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("book", book);
            model.addAttribute("bookId", id);
            return "catalog/form";
        }
        bookService.updateBook(id, book);
        return "redirect:/catalog";
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/catalog/{id}/delete")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/catalog";
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/catalog/{id}/copies")
    public String addCopy(@PathVariable Long id, @RequestParam String barcode) {
        CreateCopyRequest request = new CreateCopyRequest(id, barcode);
        copyService.addCopy(request);
        return "redirect:/catalog/" + id;
    }
}
