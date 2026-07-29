/**
 * CartItem.java
 *
 * Represents one line in the shopping cart: a FoodItem paired
 * with the quantity the customer wants to order. Calculates its
 * own line total (unit price * quantity).
 */
public class CartItem {

    private final FoodItem foodItem;
    private int quantity;

    public CartItem(FoodItem foodItem, int quantity) {
        this.foodItem = foodItem;
        this.quantity = quantity;
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Increases the quantity of this cart line (used when the
     * same item is added to the cart more than once).
     */
    public void increaseQuantity(int amount) {
        this.quantity += amount;
    }

    /**
     * @return the line total = unit price * quantity.
     */
    public double getTotalPrice() {
        return foodItem.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("%-18s x%-4d Rs.%-10.2f Rs.%.2f",
                foodItem.getName(), quantity, foodItem.getPrice(), getTotalPrice());
    }
}
