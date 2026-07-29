import java.util.ArrayList;
import java.util.List;

/**
 * ShoppingCart.java
 *
 * Holds the list of CartItem objects for the currently logged-in
 * customer. Supports adding items (merging quantities if the item
 * is already present), removing items, viewing the cart with a
 * formatted bill layout, and calculating the grand total.
 */
public class ShoppingCart {

    private final List<CartItem> items;

    public ShoppingCart() {
        items = new ArrayList<>();
    }

    /**
     * Adds a food item to the cart. If the item already exists in
     * the cart, its quantity is increased instead of creating a
     * duplicate line - this satisfies "allow multiple quantities
     * of the same item" without producing duplicate rows.
     */
    public void addItem(FoodItem foodItem, int quantity) {
        for (CartItem cartItem : items) {
            if (cartItem.getFoodItem().getId() == foodItem.getId()) {
                cartItem.increaseQuantity(quantity);
                return;
            }
        }
        items.add(new CartItem(foodItem, quantity));
    }

    /**
     * Removes an item from the cart by food item id.
     *
     * @return true if an item was found and removed, false otherwise.
     */
    public boolean removeItem(int foodItemId) {
        return items.removeIf(cartItem -> cartItem.getFoodItem().getId() == foodItemId);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<CartItem> getItems() {
        return items;
    }

    /**
     * @return the sum of all line totals in the cart.
     */
    public double getGrandTotal() {
        double total = 0.0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    /**
     * Prints the cart contents as a formatted bill:
     * item name, quantity, unit price, line total and grand total.
     */
    public void viewCart() {
        if (isEmpty()) {
            System.out.println("\nYour cart is empty.");
            return;
        }
        System.out.println("\n========================= YOUR CART =========================");
        System.out.printf("%-18s %-6s %-13s %-10s%n", "ITEM", "QTY", "UNIT PRICE", "TOTAL");
        System.out.println("---------------------------------------------------------------");
        for (CartItem item : items) {
            System.out.println(item);
        }
        System.out.println("---------------------------------------------------------------");
        System.out.printf("GRAND TOTAL: Rs.%.2f%n", getGrandTotal());
        System.out.println("=================================================================");
    }

    /**
     * Empties the cart, typically called right after a successful payment.
     */
    public void clearCart() {
        items.clear();
    }
}
