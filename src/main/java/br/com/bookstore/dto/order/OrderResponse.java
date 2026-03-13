package br.com.bookstore.dto.order;

import br.com.bookstore.domain.OrderStatus;
import br.com.bookstore.domain.PaymentMethod;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        Long customerId,
        String customerEmail,
        String deliveryAddress,
        BigDecimal totalPrice,
        BigDecimal priceWithoutVat,
        PaymentMethod paymentMethod,
        OrderStatus status,
        OffsetDateTime createdAt,
        List<OrderItemResponse> items
) {
}
