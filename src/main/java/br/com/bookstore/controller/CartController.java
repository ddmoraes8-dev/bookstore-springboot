package br.com.bookstore.controller;

import br.com.bookstore.dto.cart.CartResponse;
import br.com.bookstore.dto.cart.UpsertCartItemRequest;
import br.com.bookstore.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/{customerId}")
    @ResponseStatus(HttpStatus.CREATED)
    public CartResponse createOrReset(@PathVariable Long customerId) {
        return cartService.createOrReset(customerId);
    }

    @GetMapping("/{customerId}")
    public CartResponse get(@PathVariable Long customerId) {
        return cartService.get(customerId);
    }

    @PutMapping("/{customerId}/items")
    public CartResponse upsertItem(@PathVariable Long customerId,
                                   @Valid @RequestBody UpsertCartItemRequest request) {
        return cartService.upsertItem(customerId, request);
    }

    @DeleteMapping("/{customerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCart(@PathVariable Long customerId) {
        cartService.deleteCart(customerId);
    }

    @DeleteMapping("/{customerId}/items/{bookId}")
    public CartResponse removeItem(@PathVariable Long customerId, @PathVariable Long bookId) {
        return cartService.removeItem(customerId, bookId);
    }
}
