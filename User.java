/**
 * User.java
 *
 * Represents the login credentials of a registered user
 * (username, password, phone number used at registration time).
 * Kept separate from Customer, because a "User" is about
 * authentication, while a "Customer" is about delivery details.
 */
public class User {

    private String username;
    private String password;
    private String phoneNumber;

    public User(String username, String password, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Checks whether the supplied password matches this user's password.
     */
    public boolean checkPassword(String candidate) {
        return this.password.equals(candidate);
    }
}
