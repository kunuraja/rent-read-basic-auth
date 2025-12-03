package com.raj.rentread.service;

import com.raj.rentread.entity.BookEntity;
import com.raj.rentread.entity.UserEntity;
import com.raj.rentread.enums.AvailabilityStatus;
import com.raj.rentread.exception.*;
import com.raj.rentread.exchange.RentalResponse;
import com.raj.rentread.repository.BookRepository;
import com.raj.rentread.repository.UserEntityRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RentalManagementService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserEntityRepository userRepository;

    // @Transactional
    public RentalResponse rentBook(Long bookId) {
        log.info("Processing rent request for book ID: {}", bookId);


        ValidateUser validateUser = getValidateUser();

        // Print user rented books for debugging  
        log.info("User {} has rented books: {}", validateUser.userEmail, validateUser.user.getRentedBooks());

        // Check if user has already 2 active rentals
        long activeRentals = validateUser.user.getRentedBooks().stream()
                .filter(book -> AvailabilityStatus.UNAVAILABLE.name().equals(book.getAvailabilityStatus()))
                .count();

        if (activeRentals >= 2) {
            log.info("User {} already has {} active rentals", validateUser.userEmail, activeRentals);
            throw new MaxRentalsExceededException("You cannot have more than 2 active rentals. Please return a book before renting a new one.");
        }

        // Find book
        BookEntity book = bookRepository.findById(bookId)
                .orElseThrow(() -> {
                    log.error("Book not found with ID: {}", bookId);
                    return new BookNotFoundException("Book not found with ID: " + bookId);
                });

        // Check if book is available
        if (!AvailabilityStatus.AVAILABLE.name().equals(book.getAvailabilityStatus())) {
            log.error("Book {} is not available for rent", bookId);
            throw new BookNotAvailableException("Book is not available for rent");
        }

        // Rent the book
        book.setRenter(validateUser.user);
        book.setAvailabilityStatus(AvailabilityStatus.UNAVAILABLE.name());
        bookRepository.save(book);

        log.info("Book {} successfully rented by user {}", bookId, validateUser.userEmail);

        return RentalResponse.builder()
                .message("Book rented successfully")
                .bookId(book.getId())
                .bookTitle(book.getTitle())
                .userId(validateUser.user.getUserId())
                .userEmail(validateUser.user.getEmail())
                .build();
    }

    // @Transactional
    public RentalResponse returnBook(Long bookId) {
        log.info("Processing return request for book ID: {}", bookId);

        ValidateUser validateUser = getValidateUser();

        // Find book
        BookEntity book = bookRepository.findById(bookId)
                .orElseThrow(() -> {
                    log.error("Book not found with ID: {}", bookId);
                    return new BookNotFoundException("Book not found with ID: " + bookId);
                });

        // Check if the book is rented by this user
        if (book.getRenter() == null || !book.getRenter().getUserId().equals(validateUser.user().getUserId())) {
            log.error("Book {} is not rented by user {}", bookId, validateUser.userEmail());
            throw new BookNotRentedByUserException("You have not rented this book");
        }

        // Return the book
        book.setRenter(null);
        book.setAvailabilityStatus(AvailabilityStatus.AVAILABLE.name());
        bookRepository.save(book);

        log.info("Book {} successfully returned by user {}", bookId, validateUser.userEmail());

        return RentalResponse.builder()
                .message("Book returned successfully")
                .bookId(book.getId())
                .bookTitle(book.getTitle())
                .userId(validateUser.user().getUserId())
                .userEmail(validateUser.user().getEmail())
                .build();
    }

    private ValidateUser getValidateUser() {
        // Get authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
       // log.info("User {} attempting to return book", userEmail);

        // Find user
        UserEntity user = userRepository.findByEmail(userEmail);
        if (user == null) {
            log.error("User not found: {}", userEmail);
            throw new UserNotFoundException("User not found with email: " + userEmail);
        }
        ValidateUser validateUser = new ValidateUser(userEmail, user);
        return validateUser;
    }

    private record ValidateUser(String userEmail, UserEntity user) {
    }
}

