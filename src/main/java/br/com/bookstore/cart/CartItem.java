package br.com.bookstore.cart;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CartItem {

    @NotNull
    private Long bookId;

    @NotNull
    @Min(1)
    private Integer quantity;

    public CartItem() {
    }

    public CartItem(Long bookId, Integer quantity) {
        this.bookId = bookId;
        this.quantity = quantity;
    }

    public Long getBookId() { return bookId; }
    public Integer getQuantity() { return quantity; }

    public void setBookId(Long bookId) { this.bookId = bookId; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
