package br.com.bookstore.messaging;

import br.com.bookstore.domain.OrderStatus;

public record OrderStatusChangedEvent(Long orderId, String customerEmail, OrderStatus status) {
}
