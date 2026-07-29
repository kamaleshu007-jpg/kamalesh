/**
 * Customer.java
 *
 * Represents the delivery profile of a logged-in user:
 * full name, contact phone number and delivery address.
 * This is separate from User (login credentials) so that a
 * user can update their delivery details without touching
 * their account credentials.
 */
public class Customer {

    private String name;
    private String phoneNumber;
    private String address;

    public Customer(String name, String phoneNumber, String address) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Prints the customer's details in a readable format.
     */
    public void displayDetails() {
        System.out.println("\n--------- CUSTOMER DETAILS ---------");
        System.out.println("Name    : " + name);
        System.out.println("Phone   : " + phoneNumber);
        System.out.println("Address : " + address);
        System.out.println("-------------------------------------");
    }
}
