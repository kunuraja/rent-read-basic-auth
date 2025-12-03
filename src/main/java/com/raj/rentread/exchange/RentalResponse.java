package com.raj.rentread.exchange;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RentalResponse {
    private String message;
    private Long bookId;
    private String bookTitle;
    private Long userId;
    private String userEmail;
}

