package br.com.bookstore.service;

import br.com.bookstore.cart.Cart;
import br.com.bookstore.cart.CartItem;
import br.com.bookstore.config.AppProperties;
import br.com.bookstore.domain.OrderStatus;
import br.com.bookstore.dto.order.CreateOrderRequest;
import br.com.bookstore.dto.order.OrderResponse;
import br.com.bookstore.entity.Book;
import br.com.bookstore.entity.BookOrder;
import br.com.bookstore.entity.BookOrderItem;
import br.com.bookstore.entity.Customer;
import br.com.bookstore.exception.BusinessException;
import br.com.bookstore.exception.NotFoundException;
import br.com.bookstore.mapper.OrderMapper;
import br.com.bookstore.messaging.InventoryDepletedEvent;
import br.com.bookstore.messaging.NotificationPublisher;
import br.com.bookstore.messaging.OrderStatusChangedEvent;
import br.com.bookstore.repository.BookOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class OrderService {

    private final BookOrderRepository orderRepository;
    private final CustomerService customerService;
    private final BookService bookService;
    private final CartService cartService;
    private final OrderMapper orderMapper;
    private final NotificationPublisher notificationPublisher;
    private final AppProperties properties;

    public OrderService(BookOrderRepository orderRepository,
                        CustomerService customerService,
                        BookService bookService,
                        CartService cartService,
                        OrderMapper orderMapper,
                        NotificationPublisher notificationPublisher,
                        AppProperties properties) {
        this.orderRepository = orderRepository;
        this.customerService = customerService;
        this.bookService = bookService;
        this.cartService = cartService;
        this.orderMapper = orderMapper;
        this.notificationPublisher = notificationPublisher;
        this.properties = properties;
    }

    @Transactional
    public OrderResponse createFromCart(Long customerId, CreateOrderRequest request) {
        Customer customer = customerService.getEntity(customerId);
        Cart cart = cartService.getCartEntity(customerId);

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new BusinessException("Cannot create order from an empty cart");
        }

        BookOrder order = new BookOrder();
        order.setCustomer(customer);
        order.setDeliveryAddress(request.deliveryAddress());
        order.setPaymentMethod(request.paymentMethod());
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(OffsetDateTime.now());

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem cartItem : cart.getItems()) {
            Book book = bookService.getEntity(cartItem.getBookId());
            validateStock(book, cartItem.getQuantity());

            book.setStock(book.getStock() - cartItem.getQuantity());

            BookOrderItem item = new BookOrderItem();
            item.setBook(book);
            item.setQuantity(cartItem.getQuantity());
            item.setUnitPrice(book.getPrice());
            item.setSubtotal(book.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
            order.addItem(item);

            total = total.add(item.getSubtotal());

            if (book.getStock() == 0) {
                notificationPublisher.publishInventoryDepleted(new InventoryDepletedEvent(book.getId(), book.getName()));
            }
        }

        order.setTotalPrice(total);
        order.setPriceWithoutVat(calculateWithoutVat(total));

        BookOrder saved = orderRepository.save(order);
        cartService.clear(customerId);
        notificationPublisher.publishOrderStatusChanged(
                new OrderStatusChangedEvent(saved.getId(), customer.getEmail(), saved.getStatus())
        );
        return orderMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public OrderResponse findById(Long id) {
        return orderMapper.toResponse(getEntity(id));
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> findAll() {
        return orderRepository.findAll().stream().map(orderMapper::toResponse).toList();
    }

    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatus status) {
        BookOrder order = getEntity(id);
        order.setStatus(status);
        BookOrder saved = orderRepository.save(order);
        notificationPublisher.publishOrderStatusChanged(
                new OrderStatusChangedEvent(saved.getId(), saved.getCustomer().getEmail(), saved.getStatus())
        );
        return orderMapper.toResponse(saved);
    }

    public BookOrder getEntity(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found: " + id));
    }

    private BigDecimal calculateWithoutVat(BigDecimal total) {
        BigDecimal divisor = BigDecimal.ONE.add(BigDecimal.valueOf(properties.getPricing().getVatRate()));
        return total.divide(divisor, 2, RoundingMode.HALF_UP);
    }

    private void validateStock(Book book, Integer requestedQuantity) {
        if (book.getStock() < requestedQuantity) {
            throw new BusinessException("Insufficient stock for book " + book.getId());
        }
    }
}
