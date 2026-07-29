/**
 * FoodItem.java
 *
 * Represents a single food item available in the restaurant menu.
 * Demonstrates ENCAPSULATION: fields are private and accessed only
 * through public getters (the price/name/id never need setters
 * because a menu item's identity should not change at runtime).
 */
public class FoodItem {

    private final int id;
    private final String name;
    private final double price;

    public FoodItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("%-3d %-18s Rs.%.2f", id, name, price);
    }
}
