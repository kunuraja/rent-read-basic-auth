package com.raj.rentread.service;

import com.raj.rentread.entity.BookEntity;
import com.raj.rentread.exception.BookNotFoundException;
import com.raj.rentread.exception.InvalidBookDataException;
import com.raj.rentread.exchange.AddBookRequest;
import com.raj.rentread.exchange.BookManagementResponse;
import com.raj.rentread.exchange.BookResponse;
import com.raj.rentread.exchange.UpdateBookRequest;
import com.raj.rentread.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookManagementService {

    @Autowired
    private BookRepository bookRepository;

    public BookManagementResponse addBook(AddBookRequest request) {
        BookEntity book = new BookEntity();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        book.setAvailabilityStatus(request.getAvailabilityStatus());

        BookEntity savedBook = bookRepository.save(book);

        return BookManagementResponse.builder()
                .bookId(savedBook.getId())
                .message("Book added successfully")
                .build();
    }

    public List<BookResponse> getAllBooks() {
        List<BookEntity> books = bookRepository.findAll();
        return books.stream()
                .map(this::convertToBookResponse)
                .collect(Collectors.toList());
    }

    public BookResponse getBookById(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidBookDataException("Invalid book ID: " + id);
        }

        BookEntity book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        return convertToBookResponse(book);
    }

    public BookManagementResponse updateBook(Long id, UpdateBookRequest request) {
        if (id == null || id <= 0) {
            throw new InvalidBookDataException("Invalid book ID: " + id);
        }

        BookEntity book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        if (StringUtils.hasText(request.getTitle())) {
            book.setTitle(request.getTitle());
        }
        if (StringUtils.hasText(request.getAuthor())) {
            book.setAuthor(request.getAuthor());
        }
        if (StringUtils.hasText(request.getGenre())) {
            book.setGenre(request.getGenre());
        }
        if (StringUtils.hasText(request.getAvailabilityStatus())) {
            book.setAvailabilityStatus(request.getAvailabilityStatus());
        }

        bookRepository.save(book);

        return BookManagementResponse.builder()
                .bookId(book.getId())
                .message("Book updated successfully")
                .build();
    }

    public BookManagementResponse deleteBook(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidBookDataException("Invalid book ID: " + id);
        }

        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException(id);
        }

        bookRepository.deleteById(id);

        return BookManagementResponse.builder()
                .bookId(id)
                .message("Book deleted successfully")
                .build();
    }

    /*public List<BookResponse> searchBooks(String title, String author, String genre, String availabilityStatus) {
        List<BookEntity> books;

        if (title != null && !title.isEmpty()) {
            books = bookRepository.findByTitleContainingIgnoreCase(title);
        } else if (author != null && !author.isEmpty()) {
            books = bookRepository.findByAuthorContainingIgnoreCase(author);
        } else if (genre != null && !genre.isEmpty()) {
            books = bookRepository.findByGenreIgnoreCase(genre);
        } else if (availabilityStatus != null && !availabilityStatus.isEmpty()) {
            books = bookRepository.findByAvailabilityStatus(availabilityStatus);
        } else {
            books = bookRepository.findAll();
        }

        return books.stream()
                .map(this::convertToBookResponse)
                .collect(Collectors.toList());
    }*/

    private BookResponse convertToBookResponse(BookEntity book) {
        return BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .genre(book.getGenre())
                .availabilityStatus(book.getAvailabilityStatus())
                .build();
    }


}
