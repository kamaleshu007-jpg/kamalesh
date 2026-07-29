import java.util.ArrayList;
import java.util.List;

/**
 * OrderHistory.java
 *
 * Keeps a record of every Order placed during the program's
 * execution (in-memory only, as required). Can display all orders
 * belonging to a specific username.
 */
public class OrderHistory {

    private final List<Order> orders;

    public OrderHistory() {
        orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    /**
     * Displays every order placed by the given user, along with a
     * running grand total of all their orders. If the user has no
     * past orders, a friendly message is shown instead.
     */
    public void displayHistory(String username) {
        List<Order> userOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getUsername().equals(username)) {
                userOrders.add(order);
            }
        }

        if (userOrders.isEmpty()) {
            System.out.println("\nYou have no past orders yet.");
            return;
        }

        System.out.println("\n===================== ORDER HISTORY =====================");
        double overallTotal = 0.0;
        for (Order order : userOrders) {
            System.out.println(order.toSummaryString());
            overallTotal += order.getTotalAmount();
        }
        System.out.println("-----------------------------------------------------------");
        System.out.printf("Total spent across %d order(s): Rs.%.2f%n", userOrders.size(), overallTotal);
        System.out.println("=============================================================");
    }
}
