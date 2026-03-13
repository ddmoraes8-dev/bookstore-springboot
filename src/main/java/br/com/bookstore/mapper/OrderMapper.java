package br.com.bookstore.mapper;

import br.com.bookstore.dto.order.OrderItemResponse;
import br.com.bookstore.dto.order.OrderResponse;
import br.com.bookstore.entity.BookOrder;
import br.com.bookstore.entity.BookOrderItem;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public OrderResponse toResponse(BookOrder order) {
        List<OrderItemResponse> items = order.getItems().stream()
                .map(this::toItemResponse)
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getCustomer().getId(),
                order.getCustomer().getEmail(),
                order.getDeliveryAddress(),
                order.getTotalPrice(),
                order.getPriceWithoutVat(),
                order.getPaymentMethod(),
                order.getStatus(),
                order.getCreatedAt(),
                items
        );
    }

    private OrderItemResponse toItemResponse(BookOrderItem item) {
        return new OrderItemResponse(
                item.getBook().getId(),
                item.getBook().getName(),
                item.getQuantity(),
                item.getUnitPrice(),
                item.getSubtotal()
        );
    }
}
