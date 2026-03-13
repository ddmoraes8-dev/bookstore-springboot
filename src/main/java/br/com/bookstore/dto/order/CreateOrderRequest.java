package br.com.bookstore.dto.order;

import br.com.bookstore.domain.PaymentMethod;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(
        @NotBlank String deliveryAddress,
        @NotNull PaymentMethod paymentMethod
) {
}
