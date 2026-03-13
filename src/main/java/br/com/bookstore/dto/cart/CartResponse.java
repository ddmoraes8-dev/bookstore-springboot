package br.com.bookstore.dto.cart;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

public record CartResponse(
        Long customerId,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt,
        List<CartItemResponse> items,
        BigDecimal total
) {
}
