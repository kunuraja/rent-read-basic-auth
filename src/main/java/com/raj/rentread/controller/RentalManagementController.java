package com.raj.rentread.controller;

import com.raj.rentread.exchange.RentalResponse;
import com.raj.rentread.service.RentalManagementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books")
@Slf4j
public class RentalManagementController {

    @Autowired
    private RentalManagementService rentalManagementService;

    // Rent a book
    @PostMapping("/{bookId}/rent")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<RentalResponse> rentBook(@PathVariable Long bookId) {
        log.info("Received request to rent book with ID: {}", bookId);
        RentalResponse response = rentalManagementService.rentBook(bookId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // Return a book
    @PostMapping("/{bookId}/return")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<RentalResponse> returnBook(@PathVariable Long bookId) {
        log.info("Received request to return book with ID: {}", bookId);
        RentalResponse response = rentalManagementService.returnBook(bookId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}

