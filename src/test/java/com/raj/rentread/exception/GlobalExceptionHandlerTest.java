package com.raj.rentread.exception;

import com.raj.rentread.exchange.ErrorResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler exceptionHandler = new GlobalExceptionHandler();
    private final MockHttpServletRequest request = new MockHttpServletRequest();

    @Test
    public void testHandleBookNotFoundException() {
        BookNotFoundException exception = new BookNotFoundException(1L);
        request.setRequestURI("/api/v1/books/1");

        ResponseEntity<ErrorResponse> response = exceptionHandler.handleBookNotFoundException(exception, request);

        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Book Not Found", response.getBody().getError());
        assertEquals("Book not found with id: 1", response.getBody().getMessage());
    }

    @Test
    public void testHandleInvalidBookDataException() {
        InvalidBookDataException exception = new InvalidBookDataException("Title is required");
        request.setRequestURI("/api/v1/books/add");

        ResponseEntity<ErrorResponse> response = exceptionHandler.handleInvalidBookDataException(exception, request);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid Book Data", response.getBody().getError());
        assertEquals("Title is required", response.getBody().getMessage());
    }

    @Test
    public void testHandleBookAlreadyExistsException() {
        BookAlreadyExistsException exception = new BookAlreadyExistsException("Test Book", "Test Author");
        request.setRequestURI("/api/v1/books/add");

        ResponseEntity<ErrorResponse> response = exceptionHandler.handleBookAlreadyExistsException(exception, request);

        assertNotNull(response);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals("Book Already Exists", response.getBody().getError());
        assertTrue(response.getBody().getMessage().contains("Test Book"));
    }

    @Test
    public void testHandleGenericException() {
        Exception exception = new RuntimeException("Unexpected error");
        request.setRequestURI("/api/v1/books");

        ResponseEntity<ErrorResponse> response = exceptionHandler.handleGenericException(exception, request);

        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Internal Server Error", response.getBody().getError());
        assertEquals("An unexpected error occurred. Please try again later.", response.getBody().getMessage());
    }
}
