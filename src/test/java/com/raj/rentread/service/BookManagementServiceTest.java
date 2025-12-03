package com.raj.rentread.service;

import com.raj.rentread.entity.BookEntity;
import com.raj.rentread.exception.BookNotFoundException;
import com.raj.rentread.exception.InvalidBookDataException;
import com.raj.rentread.exchange.AddBookRequest;
import com.raj.rentread.exchange.BookManagementResponse;
import com.raj.rentread.exchange.BookResponse;
import com.raj.rentread.exchange.UpdateBookRequest;
import com.raj.rentread.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.util.StringUtils;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookManagementServiceTest {
    @Mock
    private BookRepository bookRepository;
    @InjectMocks
    private BookManagementService bookManagementService;

    private BookEntity book;

    @BeforeEach
    void setUp() {
        book = new BookEntity();
        book.setId(1L);
        book.setTitle("Test Book");
        book.setAuthor("Test Author");
        book.setGenre("Fiction");
        book.setAvailabilityStatus("AVAILABLE");
    }

    @Test
    void testAddBook_Success() {
        AddBookRequest request = AddBookRequest.builder()
                .title("Test Book")
                .author("Test Author")
                .genre("Fiction")
                .availabilityStatus("AVAILABLE")
                .build();
        when(bookRepository.save(any(BookEntity.class))).thenReturn(book);
        BookManagementResponse response = bookManagementService.addBook(request);
        assertNotNull(response);
        assertEquals("Book added successfully", response.getMessage());
        verify(bookRepository, times(1)).save(any(BookEntity.class));
    }

    @Test
    void testGetAllBooks_Success() {
        when(bookRepository.findAll()).thenReturn(Collections.singletonList(book));
        List<BookResponse> responses = bookManagementService.getAllBooks();
        assertEquals(1, responses.size());
        assertEquals("Test Book", responses.get(0).getTitle());
    }

    @Test
    void testGetBookById_Success() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        BookResponse response = bookManagementService.getBookById(1L);
        assertNotNull(response);
        assertEquals("Test Book", response.getTitle());
    }

    @Test
    void testGetBookById_InvalidId() {
        assertThrows(InvalidBookDataException.class, () -> bookManagementService.getBookById(0L));
        assertThrows(InvalidBookDataException.class, () -> bookManagementService.getBookById(null));
    }

    @Test
    void testGetBookById_NotFound() {
        when(bookRepository.findById(anyLong())).thenReturn(Optional.empty());
        assertThrows(BookNotFoundException.class, () -> bookManagementService.getBookById(99L));
    }

    @Test
    void testUpdateBook_Success() {
        UpdateBookRequest request = UpdateBookRequest.builder()
                .title("Updated Title")
                .author("Updated Author")
                .genre("Updated Genre")
                .availabilityStatus("UNAVAILABLE")
                .build();
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.save(any(BookEntity.class))).thenReturn(book);
        BookManagementResponse response = bookManagementService.updateBook(1L, request);
        assertNotNull(response);
        assertEquals("Book updated successfully", response.getMessage());
        verify(bookRepository, times(1)).save(any(BookEntity.class));
    }

    @Test
    void testUpdateBook_InvalidId() {
        UpdateBookRequest request = UpdateBookRequest.builder().build();
        assertThrows(InvalidBookDataException.class, () -> bookManagementService.updateBook(0L, request));
        assertThrows(InvalidBookDataException.class, () -> bookManagementService.updateBook(null, request));
    }

    @Test
    void testUpdateBook_NotFound() {
        UpdateBookRequest request = UpdateBookRequest.builder().build();
        when(bookRepository.findById(anyLong())).thenReturn(Optional.empty());
        assertThrows(BookNotFoundException.class, () -> bookManagementService.updateBook(99L, request));
    }

    @Test
    void testDeleteBook_Success() {
        when(bookRepository.existsById(1L)).thenReturn(true);
        doNothing().when(bookRepository).deleteById(1L);
        BookManagementResponse response = bookManagementService.deleteBook(1L);
        assertNotNull(response);
        assertEquals("Book deleted successfully", response.getMessage());
        verify(bookRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteBook_InvalidId() {
        assertThrows(InvalidBookDataException.class, () -> bookManagementService.deleteBook(0L));
        assertThrows(InvalidBookDataException.class, () -> bookManagementService.deleteBook(null));
    }

    @Test
    void testDeleteBook_NotFound() {
        when(bookRepository.existsById(anyLong())).thenReturn(false);
        assertThrows(BookNotFoundException.class, () -> bookManagementService.deleteBook(99L));
    }
}

