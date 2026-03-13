package br.com.bookstore.messaging;

public record InventoryDepletedEvent(Long bookId, String bookName) {
}
