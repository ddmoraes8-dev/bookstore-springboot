package br.com.bookstore.dto.cart;

import java.math.BigDecimal;

public record CartItemResponse(
        Long bookId,
        String bookName,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal subtotal
) {
}
