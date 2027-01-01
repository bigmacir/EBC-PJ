package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final String orderNumber;
    private final LocalDate orderDate;
    private OrderStatus status;
    private final Customer customer;
    private final List<OrderItem> items = new ArrayList<>();

    public Order(Customer customer, OrderStatus status, LocalDate orderDate, String orderNumber) {
        this.customer = customer;
        this.status = OrderStatus.CREATED;
        this.orderDate = LocalDate.now();
        this.orderNumber = orderNumber;
    }

    public void addItem(OrderItem item) {
        if (item == null || item.getQuantity() <= 0) {
            throw new IllegalArgumentException("Neplatná položka objednávky");
        }
        items.add(item);
    }

    public double calculateTotalPrice() {
        return items.stream()
                .mapToDouble(i -> i.getUnitPrice() * i.getQuantity())
                .sum();
    }

    public String getOrderNumber() { return orderNumber; }
    public LocalDate getOrderDate() { return orderDate; }
    public Customer getCustomer() { return customer; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
}
