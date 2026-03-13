package br.com.bookstore.service;

import br.com.bookstore.cart.Cart;
import br.com.bookstore.cart.CartItem;
import br.com.bookstore.config.AppProperties;
import br.com.bookstore.dto.cart.CartItemResponse;
import br.com.bookstore.dto.cart.CartResponse;
import br.com.bookstore.dto.cart.UpsertCartItemRequest;
import br.com.bookstore.entity.Book;
import br.com.bookstore.exception.BusinessException;
import br.com.bookstore.exception.NotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {

    private final RedisTemplate<String, Cart> redisTemplate;
    private final CustomerService customerService;
    private final BookService bookService;
    private final AppProperties properties;
    private final ObjectMapper objectMapper;

    public CartService(RedisTemplate<String, Cart> redisTemplate,
                       CustomerService customerService,
                       BookService bookService,
                       AppProperties properties,
                       ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.customerService = customerService;
        this.bookService = bookService;
        this.properties = properties;
        this.objectMapper = objectMapper;
    }

    public CartResponse createOrReset(Long customerId) {
        customerService.getEntity(customerId);
        Cart cart = new Cart();
        cart.setCustomerId(customerId);
        cart.setCreatedAt(OffsetDateTime.now());
        cart.setUpdatedAt(OffsetDateTime.now());
        cart.setItems(new ArrayList<>());
        save(cart);
        return toResponse(cart);
    }

    public CartResponse get(Long customerId) {
        customerService.getEntity(customerId);
        return toResponse(getOrCreate(customerId));
    }

    public CartResponse upsertItem(Long customerId, UpsertCartItemRequest request) {
        customerService.getEntity(customerId);
        Book book = bookService.getEntity(request.bookId());
        if (request.quantity() > book.getStock()) {
            throw new BusinessException("Requested quantity exceeds current stock");
        }

        Cart cart = getOrCreate(customerId);
        CartItem existing = cart.getItems().stream()
                .filter(item -> item.getBookId().equals(request.bookId()))
                .findFirst()
                .orElse(null);

        if (existing == null) {
            cart.getItems().add(new CartItem(request.bookId(), request.quantity()));
        } else {
            existing.setQuantity(request.quantity());
        }

        cart.setUpdatedAt(OffsetDateTime.now());
        save(cart);
        return toResponse(cart);
    }

    public void deleteCart(Long customerId) {
        customerService.getEntity(customerId);
        redisTemplate.delete(key(customerId));
    }

    public CartResponse removeItem(Long customerId, Long bookId) {
        Cart cart = getOrCreate(customerId);
        boolean removed = cart.getItems().removeIf(item -> item.getBookId().equals(bookId));
        if (!removed) {
            throw new NotFoundException("Book not found in cart: " + bookId);
        }
        cart.setUpdatedAt(OffsetDateTime.now());
        save(cart);
        return toResponse(cart);
    }

    public Cart getCartEntity(Long customerId) {
        return getOrCreate(customerId);
    }

    public void clear(Long customerId) {
        redisTemplate.delete(key(customerId));
    }

    private Cart getOrCreate(Long customerId) {
        Object cached = redisTemplate.opsForValue().get(key(customerId));
        if (cached != null) {
            return cached instanceof Cart
                    ? (Cart) cached
                    : objectMapper.convertValue(cached, Cart.class);
        }
        Cart newCart = new Cart();
        newCart.setCustomerId(customerId);
        newCart.setCreatedAt(OffsetDateTime.now());
        newCart.setUpdatedAt(OffsetDateTime.now());
        newCart.setItems(new ArrayList<>());
        save(newCart);
        return newCart;
    }

    private void save(Cart cart) {
        redisTemplate.opsForValue().set(
                key(cart.getCustomerId()),
                cart,
                Duration.ofMinutes(properties.getCart().getTtlMinutes())
        );
    }

    private String key(Long customerId) {
        return "cart:customer:" + customerId;
    }

    private CartResponse toResponse(Cart cart) {
        List<CartItemResponse> items = cart.getItems().stream().map(item -> {
            Book book = bookService.getEntity(item.getBookId());
            BigDecimal subtotal = book.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            return new CartItemResponse(book.getId(), book.getName(), item.getQuantity(), book.getPrice(), subtotal);
        }).toList();

        BigDecimal total = items.stream()
                .map(CartItemResponse::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new CartResponse(cart.getCustomerId(), cart.getCreatedAt(), cart.getUpdatedAt(), items, total);
    }
}
