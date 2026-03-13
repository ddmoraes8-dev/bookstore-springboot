package br.com.bookstore.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private final Cart cart = new Cart();
    private final Pricing pricing = new Pricing();
    private final Jms jms = new Jms();

    public Cart getCart() { return cart; }
    public Pricing getPricing() { return pricing; }
    public Jms getJms() { return jms; }

    public static class Cart {
        private long ttlMinutes = 30;
        public long getTtlMinutes() { return ttlMinutes; }
        public void setTtlMinutes(long ttlMinutes) { this.ttlMinutes = ttlMinutes; }
    }

    public static class Pricing {
        private double vatRate = 0.20;
        public double getVatRate() { return vatRate; }
        public void setVatRate(double vatRate) { this.vatRate = vatRate; }
    }

    public static class Jms {
        private final Queue queue = new Queue();
        public Queue getQueue() { return queue; }

        public static class Queue {
            private String orderStatus;
            private String inventory;
            public String getOrderStatus() { return orderStatus; }
            public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
            public String getInventory() { return inventory; }
            public void setInventory(String inventory) { this.inventory = inventory; }
        }
    }
}
