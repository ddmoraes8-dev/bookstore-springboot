package br.com.bookstore.dto.book;

import br.com.bookstore.domain.BookCategory;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record BookResponse(
        Long id,
        String name,
        String isbn,
        OffsetDateTime dateCreated,
        String publicationHouse,
        BookCategory category,
        BigDecimal price,
        Integer stock
) {
}
