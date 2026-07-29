import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Order.java
 *
 * Represents a completed order once payment has been made.
 * Stores a snapshot of the cart items (so later cart changes don't
 * affect past orders), the customer at the time of order, the
 * payment method used, the total amount and the timestamp.
 *
 * Each Order is assigned a unique, auto-incrementing order id via
 * a static counter shared across all Order instances.
 */
public class Order {

    private static int orderCounter = 1000;

    private final int orderId;
    private final String username;
    private final Customer customer;
    private final List<CartItem> items;
    private final String paymentMethod;
    private final double totalAmount;
    private final LocalDateTime orderDateTime;

    public Order(String username, Customer customer, List<CartItem> items,
                 String paymentMethod, double totalAmount) {
        this.orderId = ++orderCounter;
        this.username = username;
        this.customer = customer;
        this.items = items;
        this.paymentMethod = paymentMethod;
        this.totalAmount = totalAmount;
        this.orderDateTime = LocalDateTime.now();
    }

    public int getOrderId() {
        return orderId;
    }

    public String getUsername() {
        return username;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDateTime getOrderDateTime() {
        return orderDateTime;
    }

    /**
     * Prints a full formatted receipt for this order, including
     * customer info, ordered items, payment method, total amount
     * and the date/time the order was placed.
     */
    public void printReceipt() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("\n============== ORDER RECEIPT ==============");
        System.out.println("Order ID   : " + orderId);
        System.out.println("Date/Time  : " + orderDateTime.format(formatter));
        System.out.println("--------------------------------------------");
        System.out.println("Customer   : " + customer.getName());
        System.out.println("Phone      : " + customer.getPhoneNumber());
        System.out.println("Address    : " + customer.getAddress());
        System.out.println("--------------------------------------------");
        System.out.printf("%-18s %-6s %-13s %-10s%n", "ITEM", "QTY", "UNIT PRICE", "TOTAL");
        for (CartItem item : items) {
            System.out.println(item);
        }
        System.out.println("--------------------------------------------");
        System.out.println("Payment Method : " + paymentMethod);
        System.out.printf("TOTAL PAID     : Rs.%.2f%n", totalAmount);
        System.out.println("============================================");
        System.out.println("        Thank you for your order!");
        System.out.println("============================================");
    }

    /**
     * Short one-line summary used when listing order history.
     */
    public String toSummaryString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return String.format("Order #%-6d | %s | %-18s | Rs.%.2f",
                orderId, orderDateTime.format(formatter), paymentMethod, totalAmount);
    }
}
