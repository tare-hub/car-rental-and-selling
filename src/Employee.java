
/**
 * @author hp
 * @version 1.0
 * Manually modified for Reverse Engineering
 */
public class Employee {

    private Integer employeeID;
    private String name;
    private String phone;
    private String role;

    public Rental m_Rental;
    public Sale m_Sale;
    public Payment m_Payment;

    // Default constructor
    public Employee() {
    }

    // Parameterized constructor
    public Employee(Integer employeeID, String name, String phone, String role) {
        this.employeeID = employeeID;
        this.name = name;
        this.phone = phone;
        this.role = role;
    }

    // Getters and setters
    public Integer getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(Integer employeeID) {
        this.employeeID = employeeID;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // Employee operations
    public void inspectVehicle() {
        System.out.println("Employee inspects a vehicle.");
    }

    public void manageRental() {
        System.out.println("Employee manages a rental.");
    }

    public void processPayment() {
        System.out.println("Employee processes a payment.");
    }

    public void recordSale() {
        System.out.println("Employee records a vehicle sale.");
    }

    public void registerCustomer() {
        System.out.println("Employee registers a customer.");
    }
}
