import java.util.ArrayList;

/**
 * Payment.java
 *
 * Responsible for processing a payment for a given shopping cart.
 * On successful payment it creates an Order (a permanent record),
 * stores it in the OrderHistory, and clears the shopping cart.
 *
 * Kept as a separate class (rather than folding this logic into
 * ShoppingCart or Main) to keep responsibilities single-purpose:
 * ShoppingCart only manages cart state, Payment only handles the
 * checkout/payment workflow.
 */
public class Payment {

    /**
     * Processes payment for the given cart and returns the resulting Order.
     *
     * @param username      the logged-in user placing the order
     * @param customer      the customer's delivery details
     * @param cart          the shopping cart being checked out
     * @param paymentMethod "Cash", "UPI" or "Credit/Debit Card"
     * @param history       the order history to record this order in
     * @return the newly created Order
     */
    public static Order processPayment(String username, Customer customer, ShoppingCart cart,
                                        String paymentMethod, OrderHistory history) {
        // Take a snapshot copy of the cart items so future cart changes
        // do not retroactively alter this historical order.
        Order order = new Order(username, customer, new ArrayList<>(cart.getItems()),
                paymentMethod, cart.getGrandTotal());
        history.addOrder(order);
        cart.clearCart();
        return order;
    }
}
