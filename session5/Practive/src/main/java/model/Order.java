package model;

import java.util.HashMap;
import java.util.Map;

public class Order {

    private String orderId;
    private Map<MenuItem, Integer> items = new HashMap<>();
    private OrderStatus status;

    public Order(String orderId) {
        this.orderId = orderId;
        this.status = OrderStatus.PENDING;
    }

    public void addItem(MenuItem item, int quantity) {

        items.merge(item, quantity, Integer::sum);
    }

    public double calculateTotal() {

        return items.entrySet()
                .stream()
                .mapToDouble(e -> e.getKey().calculatePrice() * e.getValue())
                .sum();
    }

    public String getOrderId() {
        return orderId;
    }

    public Map<MenuItem, Integer> getItems() {
        return items;
    }

}