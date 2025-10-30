package Application;

import entities.*;
import services.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductService productService = new ProductService();
        CustomerService customerService = new CustomerService();
        AdminService adminService = new AdminService();
        OrderService orderService = new OrderService();

        while (true) {
            System.out.println("\n1. Admin Menu\n2. Customer Menu\n3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> adminMenu(sc, productService, adminService, orderService);
                case 2 -> customerMenu(sc, customerService, productService, orderService);
                case 3 -> { System.out.println("Exiting..."); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void adminMenu(Scanner sc, ProductService ps, AdminService as, OrderService os) {
        while (true) {
            System.out.println("\nAdmin Menu:\n1. Add Product\n2. Remove Product\n3. View Products\n4. Create Admin\n5. View Admins\n6. Update Order Status\n7. View Orders\n8. Return");
            System.out.print("Choose an option: ");
            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {
                case 1 -> {
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Stock Quantity: ");
                    int qty = sc.nextInt();
                    ps.addProduct(new Product(id, name, price, qty));
                    System.out.println("Product added successfully!");
                }
                case 2 -> {
                    System.out.print("Enter Product ID to remove: ");
                    ps.removeProduct(sc.nextInt());
                }
                case 3 -> ps.getAllProducts().forEach(System.out::println);
                case 4 -> {
                    System.out.print("Enter Admin ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Username: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    as.addAdmin(new Admin(id, name, email));
                    System.out.println("Admin created successfully!");
                }
                case 5 -> as.getAllAdmins().forEach(System.out::println);
                case 6 -> {
                    System.out.print("Enter Order ID: ");
                    int oid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new status (Completed/Delivered/Cancelled): ");
                    String status = sc.nextLine();
                    os.updateStatus(oid, status);
                }
                case 7 -> os.getAllOrders().forEach(System.out::println);
                case 8 -> { return; }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private static void customerMenu(Scanner sc, CustomerService cs, ProductService ps, OrderService os) {
        while (true) {
            System.out.println("\nCustomer Menu:\n1. Create Customer\n2. View Customers\n3. Place Order\n4. View Orders\n5. View Products\n6. Return");
            System.out.print("Choose an option: ");
            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {
                case 1 -> {
                    System.out.print("Enter User ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Username: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();
                    cs.addCustomer(new Customer(id, name, email, address));
                    System.out.println("Customer created successfully!");
                }
                case 2 -> cs.getAllCustomers().forEach(System.out::println);
                case 3 -> {
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();
                    Customer customer = cs.findById(cid);
                    if (customer == null) { System.out.println("Customer not found!"); break; }

                    List<ProductQuantityPair> pqList = new ArrayList<>();
                    while (true) {
                        System.out.print("Enter Product ID to add to order (or -1 to complete): ");
                        int pid = sc.nextInt();
                        if (pid == -1) break;
                        Product p = ps.findById(pid);
                        if (p == null) { System.out.println("Invalid product!"); continue; }
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();
                        pqList.add(new ProductQuantityPair(p, qty));
                        p.setStockQuantity(p.getStockQuantity() - qty);
                    }
                    os.addOrder(new Order(customer, pqList));
                    System.out.println("Order placed successfully!");
                }
                case 4 -> {
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();
                    Customer c = cs.findById(cid);
                    if (c != null)
                        os.getOrdersByCustomer(c).forEach(System.out::println);
                    else System.out.println("Customer not found!");
                }
                case 5 -> ps.getAllProducts().forEach(System.out::println);
                case 6 -> { return; }
                default -> System.out.println("Invalid option!");
            }
        }
    }
}

