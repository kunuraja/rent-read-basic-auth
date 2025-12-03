package com.raj.rentread.controller;

import com.raj.rentread.exchange.AddBookRequest;
import com.raj.rentread.exchange.BookManagementResponse;
import com.raj.rentread.exchange.BookResponse;
import com.raj.rentread.exchange.UpdateBookRequest;
import com.raj.rentread.service.BookManagementService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class BookManagementController {

    @Autowired
    private BookManagementService bookManagementService;

    // CREATE - Add a new book (ADMIN only)
    @PostMapping("/books/add")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookManagementResponse> addBook(@Validated @RequestBody AddBookRequest addBookRequest) {
        BookManagementResponse response = bookManagementService.addBook(addBookRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // READ - Get all books
    @GetMapping("/books")
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<BookResponse>> getAllBooks() {
        List<BookResponse> books = bookManagementService.getAllBooks();
        return ResponseEntity.ok(books);
    }

    // READ - Get book by ID (ADMIN only)
    @GetMapping("/books/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookResponse> getBookById(@PathVariable Long id) {
        BookResponse book = bookManagementService.getBookById(id);
        return ResponseEntity.ok(book);
    }

    // UPDATE - Update book by ID (ADMIN only)
    @PutMapping("/books/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookManagementResponse> updateBook(@PathVariable Long id, @Validated @RequestBody UpdateBookRequest updateBookRequest) {
        BookManagementResponse response = bookManagementService.updateBook(id, updateBookRequest);
        return ResponseEntity.ok(response);
    }

    // DELETE - Delete book by ID (ADMIN only)
    @DeleteMapping("/books/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookManagementResponse> deleteBook(@PathVariable Long id) {
        BookManagementResponse response = bookManagementService.deleteBook(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // SEARCH - Search books with filters (ADMIN only)
//    @GetMapping("/books/search")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<List<BookResponse>> searchBooks(
//            @RequestParam(required = false) String title,
//            @RequestParam(required = false) String author,
//            @RequestParam(required = false) String genre,
//            @RequestParam(required = false) String availabilityStatus) {
//        List<BookResponse> books = bookManagementService.searchBooks(title, author, genre, availabilityStatus);
//        return ResponseEntity.ok(books);
//    }
}
