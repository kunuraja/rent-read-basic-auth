package com.raj.rentread.exchange;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateBookRequest {
    @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
    private String title;

    @Size(min = 1, max = 255, message = "Author must be between 1 and 255 characters")
    private String author;

    @Size(min = 1, max = 100, message = "Genre must be between 1 and 100 characters")
    private String genre;

    @Size(min = 1, max = 50, message = "Availability status must be between 1 and 50 characters")
    private String availabilityStatus;
}
