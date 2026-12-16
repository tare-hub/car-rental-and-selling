
/**
 * @author hp
 * @version 1.0
 * Manually modified for Reverse Engineering
 */
public class Administrator {

    private Integer adminID;
    private String password;
    private String username;

    public Employee m_Employee;

    // Default constructor
    public Administrator() {
    }

    // Parameterized constructor
    public Administrator(Integer adminID, String username, String password) {
        this.adminID = adminID;
        this.username = username;
        this.password = password;
    }

    // Getters and setters
    public Integer getAdminID() {
        return adminID;
    }

    public void setAdminID(Integer adminID) {
        this.adminID = adminID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Administrator operations
    public void generateReports() {
        System.out.println("Administrator generates reports.");
    }

    public void manageUsers() {
        System.out.println("Administrator manages users.");
    }

    public void manageVehicles() {
        System.out.println("Administrator manages vehicles.");
    }
}
