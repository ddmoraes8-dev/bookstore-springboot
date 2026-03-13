package br.com.bookstore.service;

import br.com.bookstore.cart.Cart;
import br.com.bookstore.cart.CartItem;
import br.com.bookstore.config.AppProperties;
import br.com.bookstore.domain.BookCategory;
import br.com.bookstore.domain.PaymentMethod;
import br.com.bookstore.dto.order.CreateOrderRequest;
import br.com.bookstore.entity.Book;
import br.com.bookstore.entity.Customer;
import br.com.bookstore.exception.BusinessException;
import br.com.bookstore.mapper.OrderMapper;
import br.com.bookstore.messaging.NotificationPublisher;
import br.com.bookstore.repository.BookOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class OrderServiceTest {

    private BookOrderRepository orderRepository;
    private CustomerService customerService;
    private BookService bookService;
    private CartService cartService;
    private NotificationPublisher notificationPublisher;
    private OrderService orderService;

    @BeforeEach
    void setup() {
        orderRepository = mock(BookOrderRepository.class);
        customerService = mock(CustomerService.class);
        bookService = mock(BookService.class);
        cartService = mock(CartService.class);
        notificationPublisher = mock(NotificationPublisher.class);
        AppProperties properties = new AppProperties();
        properties.getPricing().setVatRate(0.20);

        orderService = new OrderService(
                orderRepository,
                customerService,
                bookService,
                cartService,
                new OrderMapper(),
                notificationPublisher,
                properties
        );
    }

    @Test
    void shouldRejectOrderWhenStockIsInsufficient() {
        Customer customer = new Customer(1L, "Ana", "Silva", "ana@example.com", "9999", "Rua 1");
        Cart cart = new Cart(1L, OffsetDateTime.now(), OffsetDateTime.now(), List.of(new CartItem(1L, 3)));
        Book book = new Book(1L, "Book", "isbn", OffsetDateTime.now(), "Pub", BookCategory.TECHNOLOGY,
                BigDecimal.valueOf(10), 1);

        when(customerService.getEntity(1L)).thenReturn(customer);
        when(cartService.getCartEntity(1L)).thenReturn(cart);
        when(bookService.getEntity(1L)).thenReturn(book);

        CreateOrderRequest request = new CreateOrderRequest("Rua 2", PaymentMethod.PIX);

        assertThrows(BusinessException.class, () -> orderService.createFromCart(1L, request));
        verify(orderRepository, never()).save(any());
    }
}
