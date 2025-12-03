package com.raj.rentread.service;

import com.raj.rentread.entity.BookEntity;
import com.raj.rentread.entity.UserEntity;
import com.raj.rentread.enums.AvailabilityStatus;
import com.raj.rentread.exception.*;
import com.raj.rentread.exchange.RentalResponse;
import com.raj.rentread.repository.BookRepository;
import com.raj.rentread.repository.UserEntityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RentalManagementServiceTest {
    @Mock
    private BookRepository bookRepository;
    @Mock
    private UserEntityRepository userRepository;
    @Mock
    private Authentication authentication;
    @InjectMocks
    private RentalManagementService rentalManagementService;

    private UserEntity user;
    private BookEntity book;

    @BeforeEach
    void setUp() {
        user = UserEntity.builder()
                .userId(1L)
                .email("user@example.com")
                .rentedBooks(new HashSet<>())
                .build();
        book = new BookEntity();
        book.setId(10L);
        book.setTitle("Test Book");
        book.setAvailabilityStatus(AvailabilityStatus.AVAILABLE.name());
    }

    private void mockSecurityContext(String email) {
        when(authentication.getName()).thenReturn(email);
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }

    @Test
    void testRentBook_Success() {
        mockSecurityContext(user.getEmail());
        when(userRepository.findByEmail(user.getEmail())).thenReturn(user);
        when(bookRepository.findById(book.getId())).thenReturn(Optional.of(book));
        when(bookRepository.save(any(BookEntity.class))).thenReturn(book);

        RentalResponse response = rentalManagementService.rentBook(book.getId());
        assertNotNull(response);
        assertEquals("Book rented successfully", response.getMessage());
        verify(bookRepository, times(1)).save(any(BookEntity.class));
    }

    @Test
    void testRentBook_MaxRentalsExceeded() {
        mockSecurityContext(user.getEmail());
        BookEntity rentedBook1 = new BookEntity();
        rentedBook1.setAvailabilityStatus(AvailabilityStatus.UNAVAILABLE.name());
        BookEntity rentedBook2 = new BookEntity();
        rentedBook2.setAvailabilityStatus(AvailabilityStatus.UNAVAILABLE.name());
        user.getRentedBooks().add(rentedBook1);
        user.getRentedBooks().add(rentedBook2);

        System.out.println("All books rented by user: " + user.getRentedBooks());

        when(userRepository.findByEmail(user.getEmail())).thenReturn(user);
        //when(bookRepository.findById(book.getId())).thenReturn(Optional.of(book));

        assertThrows(MaxRentalsExceededException.class, () -> rentalManagementService.rentBook(book.getId()));
    }

    @Test
    void testRentBook_BookNotFound() {
        mockSecurityContext(user.getEmail());
        when(userRepository.findByEmail(user.getEmail())).thenReturn(user);
        when(bookRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> rentalManagementService.rentBook(999L));
    }

    @Test
    void testRentBook_BookNotAvailable() {
        mockSecurityContext(user.getEmail());
        book.setAvailabilityStatus(AvailabilityStatus.UNAVAILABLE.name());
        when(userRepository.findByEmail(user.getEmail())).thenReturn(user);
        when(bookRepository.findById(book.getId())).thenReturn(Optional.of(book));

        assertThrows(BookNotAvailableException.class, () -> rentalManagementService.rentBook(book.getId()));
    }

    @Test
    void testRentBook_UserNotFound() {
        mockSecurityContext(user.getEmail());
        when(userRepository.findByEmail(user.getEmail())).thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> rentalManagementService.rentBook(book.getId()));
    }

    @Test
    void testReturnBook_Success() {
        mockSecurityContext(user.getEmail());
        book.setRenter(user);
        book.setAvailabilityStatus(AvailabilityStatus.UNAVAILABLE.name());
        when(userRepository.findByEmail(user.getEmail())).thenReturn(user);
        when(bookRepository.findById(book.getId())).thenReturn(Optional.of(book));
        when(bookRepository.save(any(BookEntity.class))).thenReturn(book);

        RentalResponse response = rentalManagementService.returnBook(book.getId());
        assertNotNull(response);
        assertEquals("Book returned successfully", response.getMessage());
        verify(bookRepository, times(1)).save(any(BookEntity.class));
    }

    @Test
    void testReturnBook_BookNotFound() {
        mockSecurityContext(user.getEmail());
        when(userRepository.findByEmail(user.getEmail())).thenReturn(user);
        when(bookRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> rentalManagementService.returnBook(999L));
    }

    @Test
    void testReturnBook_BookNotRentedByUser() {
        mockSecurityContext(user.getEmail());
        UserEntity anotherUser = UserEntity.builder().userId(2L).email("other@example.com").build();
        book.setRenter(anotherUser);
        when(userRepository.findByEmail(user.getEmail())).thenReturn(user);
        when(bookRepository.findById(book.getId())).thenReturn(Optional.of(book));

        assertThrows(BookNotRentedByUserException.class, () -> rentalManagementService.returnBook(book.getId()));
    }
}

