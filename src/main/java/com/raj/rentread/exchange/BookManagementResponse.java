package com.raj.rentread.exchange;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookManagementResponse {
    private Long bookId;
    private String message;
}
