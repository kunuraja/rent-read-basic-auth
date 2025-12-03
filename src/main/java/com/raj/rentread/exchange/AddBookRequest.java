package com.raj.rentread.exchange;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddBookRequest {
    @NotBlank(message = "Book title is required")
    private String title;

    @NotBlank(message = "Book author is required")
    private String author;

    @NotBlank(message = "Book genre is required")
    private String genre;

    @NotBlank(message = "Book availability status is required")
    private String availabilityStatus;
}
