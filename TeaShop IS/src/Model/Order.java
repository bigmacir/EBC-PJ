package Model;

import java.time.LocalDate;
import java.util.List;

public class Order {
    private String orderNumber;
    private LocalDate orderDate;
    private OrderStatus status;
    private Customer customer;
    private List<OrderItem> items;
}
