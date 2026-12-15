

/**
 * @author hp
 * @version 1.0
 * @created 15-Dec-2026 10:01:37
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

	public Vehicle(){

	}

	public void finalize() throws Throwable {

	}
	public Boolean checkAvailability(){
		return false;
	}

	public String getDetails(){
		return "";
	}

	public void updateStatus(){

	}
}//end Vehicle