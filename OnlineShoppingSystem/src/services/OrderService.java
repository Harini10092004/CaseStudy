package services;

import entities.*;
import java.util.*;

public class OrderService {
    private List<Order> orders = new ArrayList<>();

    public void addOrder(Order order) { orders.add(order); }
    public List<Order> getAllOrders() { return orders; }

    public void updateStatus(int orderId, String status) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId) order.setStatus(status);
        }
    }

    public List<Order> getOrdersByCustomer(Customer customer) {
        List<Order> list = new ArrayList<>();
        for (Order o : orders) {
            if (o.getCustomer().equals(customer)) list.add(o);
        }
        return list;
    }
}

