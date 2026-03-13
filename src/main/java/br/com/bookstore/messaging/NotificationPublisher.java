package br.com.bookstore.messaging;

import br.com.bookstore.config.AppProperties;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationPublisher {

    private final JmsTemplate jmsTemplate;
    private final AppProperties properties;

    public NotificationPublisher(JmsTemplate jmsTemplate, AppProperties properties) {
        this.jmsTemplate = jmsTemplate;
        this.properties = properties;
    }

    public void publishOrderStatusChanged(br.com.bookstore.messaging.OrderStatusChangedEvent event) {
        jmsTemplate.convertAndSend(properties.getJms().getQueue().getOrderStatus(), event);
    }

    public void publishInventoryDepleted(InventoryDepletedEvent event) {
        jmsTemplate.convertAndSend(properties.getJms().getQueue().getInventory(), event);
    }
}
