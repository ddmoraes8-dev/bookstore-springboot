package br.com.bookstore.dto.order;

import java.math.BigDecimal;

public record OrderItemResponse(
        Long bookId,
        String bookName,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal subtotal
) {
}
