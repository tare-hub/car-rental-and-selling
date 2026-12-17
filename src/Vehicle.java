/**
 * @author hp
 * @version 1.0
 * Manually modified for Reverse Engineering
 */
public class Vehicle {

    private Double dailyRate;
    private String make;
    private String model;
    private Double salePrice;
    private String status;
    private Integer vehicleID;
    private Integer year;

    public Rental m_Rental;
    public Sale m_Sale;

    // Default constructor
    public Vehicle() {
    }

    // Parameterized constructor
    public Vehicle(Integer vehicleID, String make, String model,
                   Integer year, Double dailyRate, Double salePrice,
                   String status) {
        this.vehicleID = vehicleID;
        this.make = make;
        this.model = model;
        this.year = year;
        this.dailyRate = dailyRate;
        this.salePrice = salePrice;
        this.status = status;
    }

    // Getters and setters
    public Double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(Double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(Double salePrice) {
        this.salePrice = salePrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getVehicleID() {
        return vehicleID;
    }

    public void setVehicleID(Integer vehicleID) {
        this.vehicleID = vehicleID;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    // Vehicle operations
    public Boolean checkAvailability() {
        return "Available".equalsIgnoreCase(status);
    }

    public String getDetails() {
        return "Vehicle ID: " + vehicleID
                + ", Make: " + make
                + ", Model: " + model
                + ", Year: " + year
                + ", Daily Rate: " + dailyRate
                + ", Sale Price: " + salePrice
                + ", Status: " + status;
    }

    public void updateStatus() {
        this.status = "Unavailable";
        System.out.println("Vehicle status updated.");
    }
}
