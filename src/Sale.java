
import java.util.Date;

/**
 * @author hp
 * @version 1.0
 * Manually modified for Reverse Engineering
 */
public class Sale {

    private Date saleDate;
    private Integer saleID;
    private Double salePrice;
    private String status;

    public Payment m_Payment;

    // Default constructor
    public Sale() {
    }

    // Parameterized constructor
    public Sale(Integer saleID, Date saleDate, Double salePrice, String status) {
        this.saleID = saleID;
        this.saleDate = saleDate;
        this.salePrice = salePrice;
        this.status = status;
    }

    // Getters and setters
    public Date getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(Date saleDate) {
        this.saleDate = saleDate;
    }

    public Integer getSaleID() {
        return saleID;
    }

    public void setSaleID(Integer saleID) {
        this.saleID = saleID;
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

    // Sale operations
    public Double calculateSalePrice() {
        return salePrice != null && salePrice > 0 ? salePrice : 0.0;
    }

    public void completeSale() {
        this.status = "Completed";
        System.out.println("Vehicle sale completed successfully.");
    }

    public void createSaleRecord() {
        this.status = "Pending";
        System.out.println("Vehicle sale record created successfully.");
    }
}
