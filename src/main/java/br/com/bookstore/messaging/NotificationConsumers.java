package br.com.bookstore.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumers {

    private static final Logger log = LoggerFactory.getLogger(NotificationConsumers.class);

    @JmsListener(destination = "${app.jms.queue.order-status}")
    public void onOrderStatus(OrderStatusChangedEvent event) {
        log.info("Simulated email notification sent to {} for order {} with status {}",
                event.customerEmail(), event.orderId(), event.status());
    }

    @JmsListener(destination = "${app.jms.queue.inventory}")
    public void onInventoryDepleted(InventoryDepletedEvent event) {
        log.info("Simulated warehouse notification: book {} - '{}' is out of stock",
                event.bookId(), event.bookName());
    }
}
