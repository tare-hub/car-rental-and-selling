

/**
 * @author hp
 * @version 1.0
 * @created 15-Dec-2026 10:01:37
 */
public class Rental {

	private Date endDate;
	private Integer rentalID;
	private Date startDate;
	private String status;
	private Double totalFee;
	public Payment m_Payment;

	public Rental(){

	}

	public void finalize() throws Throwable {

	}
	public Double calculateFee(){
		return 0;
	}

	public void closeRental(){

	}

	public void createBooking(){

	}
}//end Rental