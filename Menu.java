import java.util.ArrayList;
import java.util.List;

/**
 * Menu.java
 *
 * Holds the master list of FoodItem objects available for ordering
 * and provides methods to display the menu and to look up a food
 * item by its id. Using an ArrayList<FoodItem> demonstrates the
 * required use of the Java Collections Framework.
 */
public class Menu {

    private final List<FoodItem> foodItems;

    public Menu() {
        foodItems = new ArrayList<>();
        // Pre-load at least 10 food items with unique IDs and prices.
        foodItems.add(new FoodItem(1, "Pizza", 250.00));
        foodItems.add(new FoodItem(2, "Burger", 120.00));
        foodItems.add(new FoodItem(3, "Fried Rice", 150.00));
        foodItems.add(new FoodItem(4, "Chicken Biryani", 220.00));
        foodItems.add(new FoodItem(5, "Veg Biryani", 180.00));
        foodItems.add(new FoodItem(6, "Sandwich", 90.00));
        foodItems.add(new FoodItem(7, "Pasta", 200.00));
        foodItems.add(new FoodItem(8, "French Fries", 80.00));
        foodItems.add(new FoodItem(9, "Coke", 50.00));
        foodItems.add(new FoodItem(10, "Ice Cream", 70.00));
    }

    /**
     * Prints a formatted table of all available food items.
     */
    public void displayMenu() {
        System.out.println("\n===================== FOOD MENU =====================");
        System.out.printf("%-3s %-18s %-10s%n", "ID", "ITEM", "PRICE");
        System.out.println("------------------------------------------------------");
        for (FoodItem item : foodItems) {
            System.out.println(item);
        }
        System.out.println("======================================================");
    }

    /**
     * Finds a FoodItem by its id.
     *
     * @param id the food item id to search for
     * @return the matching FoodItem, or null if no item has that id
     */
    public FoodItem getFoodItemById(int id) {
        for (FoodItem item : foodItems) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public List<FoodItem> getFoodItems() {
        return foodItems;
    }
}
