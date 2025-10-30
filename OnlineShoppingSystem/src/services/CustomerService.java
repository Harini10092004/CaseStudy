package services;

import entities.Customer;
import java.util.*;

public class CustomerService {
    private List<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer c) { customers.add(c); }
    public List<Customer> getAllCustomers() { return customers; }
    public Customer findById(int id) {
        return customers.stream().filter(c -> c.getUserId() == id).findFirst().orElse(null);
    }
}