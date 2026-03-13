package br.com.bookstore.cart;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class Cart {

    private Long customerId;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private List<CartItem> items = new ArrayList<>();

    public Cart() {
    }

    public Cart(Long customerId, OffsetDateTime createdAt, OffsetDateTime updatedAt, List<CartItem> items) {
        this.customerId = customerId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.items = items;
    }

    public Long getCustomerId() { return customerId; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public List<CartItem> getItems() { return items; }

    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
    public void setItems(List<CartItem> items) { this.items = items; }
}
