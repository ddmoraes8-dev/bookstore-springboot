package br.com.bookstore.dto.cart;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UpsertCartItemRequest(
        @NotNull Long bookId,
        @NotNull @Min(1) Integer quantity
) {
}
