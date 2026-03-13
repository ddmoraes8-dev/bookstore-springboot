package br.com.bookstore.entity;

import br.com.bookstore.domain.OrderStatus;
import br.com.bookstore.domain.PaymentMethod;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class BookOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "delivery_address", nullable = false)
    private String deliveryAddress;

    @Column(name = "total_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPrice;

    @Column(name = "price_without_vat", nullable = false, precision = 12, scale = 2)
    private BigDecimal priceWithoutVat;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false, length = 30)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private OrderStatus status;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BookOrderItem> items = new ArrayList<>();

    public Long getId() { return id; }
    public Customer getCustomer() { return customer; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public BigDecimal getPriceWithoutVat() { return priceWithoutVat; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public OrderStatus getStatus() { return status; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public List<BookOrderItem> getItems() { return items; }

    public void setId(Long id) { this.id = id; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public void setPriceWithoutVat(BigDecimal priceWithoutVat) { this.priceWithoutVat = priceWithoutVat; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
    public void setItems(List<BookOrderItem> items) { this.items = items; }

    public void addItem(BookOrderItem item) {
        item.setOrder(this);
        this.items.add(item);
    }
}
