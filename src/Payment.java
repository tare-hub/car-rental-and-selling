
import java.util.Date;

/**
 * @author hp
 * @version 1.0
 * Manually modified for Reverse Engineering
 */
public class Payment {

    private Double amount;
    private Date paymentDate;
    private Integer paymentID;
    private String paymentMethod;
    private String status;

    // Default constructor
    public Payment() {
    }

    // Parameterized constructor
    public Payment(Integer paymentID, Double amount, Date paymentDate,
                   String paymentMethod, String status) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    // Getters and setters
    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Integer getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(Integer paymentID) {
        this.paymentID = paymentID;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Payment operations
    public void generateReceipt() {
        System.out.println("Payment receipt generated.");
    }

    public void recordPayment() {
        if (validatePayment()) {
            this.status = "Completed";
            System.out.println("Payment recorded successfully.");
        } else {
            this.status = "Failed";
            System.out.println("Invalid payment amount.");
        }
    }

    public Boolean validatePayment() {
        return amount != null && amount > 0;
    }
}
