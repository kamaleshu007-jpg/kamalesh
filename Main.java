import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Main.java
 *
 * Entry point of the Online Food Ordering System.
 * Drives the menu-driven console loop, manages the current login
 * session, and wires together all the other classes (Authentication,
 * Menu, ShoppingCart, Payment, OrderHistory, Customer).
 *
 * Design notes:
 *  - Each registered user gets their own ShoppingCart and Customer
 *    profile, stored in HashMaps keyed by username, so their cart
 *    and details persist across login/logout within the same run.
 *  - All console input is read through small validated helper
 *    methods (readInt, readNonEmptyLine, readPhoneNumber) so invalid
 *    input never crashes the program.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final Authentication auth = new Authentication();
    private static final Menu menu = new Menu();
    private static final OrderHistory orderHistory = new OrderHistory();

    // Per-user data, keyed by username.
    private static final Map<String, Customer> customerProfiles = new HashMap<>();
    private static final Map<String, ShoppingCart> userCarts = new HashMap<>();

    // Session state.
    private static User currentUser = null;

    public static void main(String[] args) {
        System.out.println("Welcome to the Online Food Ordering System!");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1 -> handleRegister();
                    case 2 -> handleLogin();
                    case 3 -> handleCustomerDetails();
                    case 4 -> handleViewMenu();
                    case 5 -> handleAddToCart();
                    case 6 -> handleRemoveFromCart();
                    case 7 -> handleViewCart();
                    case 8 -> handleMakePayment();
                    case 9 -> handleOrderHistory();
                    case 10 -> handleLogout();
                    case 11 -> running = !handleExit();
                    default -> System.out.println("Invalid choice! Please select a number between 1 and 11.");
                }
            } catch (Exception e) {
                // Safety net so an unexpected error never crashes the app.
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }

        scanner.close();
    }

    // ------------------------------------------------------------------
    // Menu display
    // ------------------------------------------------------------------

    private static void printMainMenu() {
        System.out.println("\n====== ONLINE FOOD ORDER ======");
        if (currentUser != null) {
            System.out.println("(Logged in as: " + currentUser.getUsername() + ")");
        }
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Customer Details");
        System.out.println("4. View Menu");
        System.out.println("5. Add To Cart");
        System.out.println("6. Remove From Cart");
        System.out.println("7. View Cart");
        System.out.println("8. Make Payment");
        System.out.println("9. Order History");
        System.out.println("10. Logout");
        System.out.println("11. Exit");
        System.out.println("================================");
    }

    // ------------------------------------------------------------------
    // 1. Registration
    // ------------------------------------------------------------------

    private static void handleRegister() {
        System.out.println("\n--- Register New Account ---");
        String username = readNonEmptyLine("Choose a username: ");

        if (auth.isUsernameTaken(username)) {
            System.out.println("Registration failed: username '" + username + "' is already taken.");
            return;
        }

        String password = readValidPassword("Choose a password (min 4 characters): ");
        String phone = readPhoneNumber("Enter phone number (10 digits): ");

        boolean success = auth.register(username, password, phone);
        if (success) {
            System.out.println("Registration successful! You can now log in.");
        } else {
            System.out.println("Registration failed: username already exists.");
        }
    }

    // ------------------------------------------------------------------
    // 2. Login
    // ------------------------------------------------------------------

    private static void handleLogin() {
        if (currentUser != null) {
            System.out.println("You are already logged in as '" + currentUser.getUsername() + "'. Please logout first.");
            return;
        }

        System.out.println("\n--- Login ---");
        String username = readNonEmptyLine("Username: ");
        String password = readNonEmptyLine("Password: ");

        User user = auth.login(username, password);
        if (user == null) {
            System.out.println("Login failed: incorrect username or password.");
            return;
        }

        currentUser = user;
        userCarts.putIfAbsent(username, new ShoppingCart());
        System.out.println("Login successful! Welcome, " + username + ".");
    }

    // ------------------------------------------------------------------
    // 3. Customer Details
    // ------------------------------------------------------------------

    private static void handleCustomerDetails() {
        if (!requireLogin()) return;

        System.out.println("\n--- Customer Details ---");
        Customer existing = customerProfiles.get(currentUser.getUsername());
        if (existing != null) {
            System.out.println("Current details on file:");
            existing.displayDetails();
            String update = readNonEmptyLine("Update these details? (yes/no): ");
            if (!update.equalsIgnoreCase("yes")) {
                return;
            }
        }

        String name = readNonEmptyLine("Enter full name: ");
        String phone = readPhoneNumber("Enter phone number (10 digits): ");
        String address = readNonEmptyLine("Enter delivery address: ");

        Customer customer = new Customer(name, phone, address);
        customerProfiles.put(currentUser.getUsername(), customer);
        System.out.println("Customer details saved successfully.");
    }

    // ------------------------------------------------------------------
    // 4. View Menu
    // ------------------------------------------------------------------

    private static void handleViewMenu() {
        menu.displayMenu();
    }

    // ------------------------------------------------------------------
    // 5. Add To Cart
    // ------------------------------------------------------------------

    private static void handleAddToCart() {
        if (!requireLogin()) return;

        menu.displayMenu();
        int id = readInt("Enter the ID of the item to add: ");
        FoodItem item = menu.getFoodItemById(id);
        if (item == null) {
            System.out.println("Invalid item ID. Please choose an ID from the menu.");
            return;
        }

        int quantity = readPositiveInt("Enter quantity: ");
        ShoppingCart cart = userCarts.get(currentUser.getUsername());
        cart.addItem(item, quantity);
        System.out.printf("Added %d x %s to your cart.%n", quantity, item.getName());
    }

    // ------------------------------------------------------------------
    // 6. Remove From Cart
    // ------------------------------------------------------------------

    private static void handleRemoveFromCart() {
        if (!requireLogin()) return;

        ShoppingCart cart = userCarts.get(currentUser.getUsername());
        if (cart.isEmpty()) {
            System.out.println("Your cart is already empty.");
            return;
        }

        cart.viewCart();
        int id = readInt("Enter the ID of the item to remove: ");
        boolean removed = cart.removeItem(id);
        if (removed) {
            System.out.println("Item removed from cart.");
            cart.viewCart();
        } else {
            System.out.println("That item is not in your cart.");
        }
    }

    // ------------------------------------------------------------------
    // 7. View Cart
    // ------------------------------------------------------------------

    private static void handleViewCart() {
        if (!requireLogin()) return;
        ShoppingCart cart = userCarts.get(currentUser.getUsername());
        cart.viewCart();
    }

    // ------------------------------------------------------------------
    // 8. Make Payment
    // ------------------------------------------------------------------

    private static void handleMakePayment() {
        if (!requireLogin()) return;

        ShoppingCart cart = userCarts.get(currentUser.getUsername());
        if (cart.isEmpty()) {
            System.out.println("Cannot checkout: your cart is empty. Add items first.");
            return;
        }

        Customer customer = customerProfiles.get(currentUser.getUsername());
        if (customer == null) {
            System.out.println("Please enter your customer details (option 3) before making a payment.");
            return;
        }

        cart.viewCart();
        System.out.println("\nSelect payment method:");
        System.out.println("1. Cash");
        System.out.println("2. UPI");
        System.out.println("3. Credit/Debit Card");
        int choice = readInt("Enter choice (1-3): ");

        String method = switch (choice) {
            case 1 -> "Cash";
            case 2 -> "UPI";
            case 3 -> "Credit/Debit Card";
            default -> null;
        };

        if (method == null) {
            System.out.println("Invalid payment method selected. Payment cancelled.");
            return;
        }

        Order order = Payment.processPayment(currentUser.getUsername(), customer, cart, method, orderHistory);
        System.out.println("\nPayment successful!");
        order.printReceipt();
    }

    // ------------------------------------------------------------------
    // 9. Order History
    // ------------------------------------------------------------------

    private static void handleOrderHistory() {
        if (!requireLogin()) return;
        orderHistory.displayHistory(currentUser.getUsername());
    }

    // ------------------------------------------------------------------
    // 10. Logout
    // ------------------------------------------------------------------

    private static void handleLogout() {
        if (currentUser == null) {
            System.out.println("You are not logged in.");
            return;
        }
        System.out.println("Goodbye, " + currentUser.getUsername() + ". You have been logged out.");
        currentUser = null;
    }

    // ------------------------------------------------------------------
    // 11. Exit
    // ------------------------------------------------------------------

    /**
     * @return true if the user confirmed exit (program should stop),
     *         false if the user cancelled (program should keep running).
     */
    private static boolean handleExit() {
        String confirm = readNonEmptyLine("Are you sure you want to exit? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println("Thank you for using the Online Food Ordering System. Goodbye!");
            return true;
        }
        System.out.println("Exit cancelled.");
        return false;
    }

    // ------------------------------------------------------------------
    // Helper / validation utilities
    // ------------------------------------------------------------------

    /**
     * Ensures a user is logged in before allowing an action.
     */
    private static boolean requireLogin() {
        if (currentUser == null) {
            System.out.println("Please login first (option 2).");
            return false;
        }
        return true;
    }

    /**
     * Reads an integer from the console, re-prompting on invalid input.
     */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    /**
     * Reads a positive integer (> 0), re-prompting until valid.
     */
    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Please enter a number greater than 0.");
        }
    }

    /**
     * Reads a non-empty line of text, re-prompting if left blank.
     */
    private static String readNonEmptyLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    /**
     * Reads a password, enforcing a minimum length of 4 characters.
     */
    private static String readValidPassword(String prompt) {
        while (true) {
            String password = readNonEmptyLine(prompt);
            if (password.length() >= 4) {
                return password;
            }
            System.out.println("Password must be at least 4 characters long.");
        }
    }

    /**
     * Reads and validates a 10-digit phone number.
     */
    private static String readPhoneNumber(String prompt) {
        while (true) {
            String phone = readNonEmptyLine(prompt);
            if (phone.matches("\\d{10}")) {
                return phone;
            }
            System.out.println("Invalid phone number. Please enter exactly 10 digits.");
        }
    }
}
