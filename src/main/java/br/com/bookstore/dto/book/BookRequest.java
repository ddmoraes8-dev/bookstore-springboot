package br.com.bookstore.dto.book;

import br.com.bookstore.domain.BookCategory;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record BookRequest(
        @NotBlank String name,
        @NotBlank String isbn,
        @NotBlank String publicationHouse,
        @NotNull BookCategory category,
        @NotNull @DecimalMin("0.00") BigDecimal price,
        @NotNull @Min(0) Integer stock
) {
}
