import java.util.HashMap;
import java.util.Map;

/**
 * Authentication.java
 *
 * Manages the collection of registered users and handles
 * registration and login logic. Uses a HashMap<String, User>
 * keyed by username for O(1) duplicate-checking and lookups.
 */
public class Authentication {

    private final Map<String, User> users;

    public Authentication() {
        users = new HashMap<>();
    }

    /**
     * Registers a new user if the username is not already taken.
     *
     * @return true if registration succeeded, false if the username
     *         is already in use.
     */
    public boolean register(String username, String password, String phoneNumber) {
        if (users.containsKey(username)) {
            return false; // duplicate username
        }
        users.put(username, new User(username, password, phoneNumber));
        return true;
    }

    /**
     * Attempts to authenticate a user with the given credentials.
     *
     * @return the matching User object if credentials are correct,
     *         otherwise null.
     */
    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.checkPassword(password)) {
            return user;
        }
        return null;
    }

    public boolean isUsernameTaken(String username) {
        return users.containsKey(username);
    }
}
