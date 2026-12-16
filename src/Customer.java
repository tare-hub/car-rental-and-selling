
/**
 * @author hp
 * @version 1.0
 * Manually modified for Reverse Engineering
 */
public class Customer {

    private String address;
    private Integer customerID;
    private String email;
    private String name;
    private String phone;

    public Rental m_Rental;
    public Sale m_Sale;

    // Default constructor
    public Customer() {
    }

    // Parameterized constructor
    public Customer(Integer customerID, String name, String phone,
                    String email, String address) {
        this.customerID = customerID;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    // Getters and setters
    public Integer getCustomerID() {
        return customerID;
    }

    public void setCustomerID(Integer customerID) {
        this.customerID = customerID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Customer operations
    public void makePayment() {
        System.out.println("Customer makes a payment.");
    }

    public void purchaseVehicle() {
        System.out.println("Customer requests to purchase a vehicle.");
    }

    public void requestRental() {
        System.out.println("Customer requests to rent a vehicle.");
    }
}
