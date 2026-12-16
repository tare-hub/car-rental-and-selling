
import java.util.Date;

/**
 * @author hp
 * @version 1.0
 * Manually modified for Reverse Engineering
 */
public class Rental {

    private Date endDate;
    private Integer rentalID;
    private Date startDate;
    private String status;
    private Double totalFee;

    public Payment m_Payment;

    // Default constructor
    public Rental() {
    }

    // Parameterized constructor
    public Rental(Integer rentalID, Date startDate, Date endDate,
                  String status, Double totalFee) {
        this.rentalID = rentalID;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.totalFee = totalFee;
    }

    // Getters and setters
    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Integer getRentalID() {
        return rentalID;
    }

    public void setRentalID(Integer rentalID) {
        this.rentalID = rentalID;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(Double totalFee) {
        this.totalFee = totalFee;
    }

    // Rental operations
    public Double calculateFee() {
        if (startDate == null || endDate == null || totalFee == null) {
            return 0.0;
        }
        return totalFee;
    }

    public void closeRental() {
        this.status = "Completed";
        System.out.println("Rental closed successfully.");
    }

    public void createBooking() {
        this.status = "Booked";
        System.out.println("Rental booking created successfully.");
    }
}
