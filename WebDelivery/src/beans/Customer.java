package beans;

import java.util.ArrayList;
import java.util.Date;

public class Customer extends User {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<String> ordersOfCustomer; // sve dosadasnje porudzbine
	private int cartOfCustomerId; // id korpe 
	private double collectedPoints;
	private String customerType;
	
	public Customer () {
		super();
	}
	
	//Konstruktor koji se poziva pri registraciji (odredjena polja se automatski postavljaju za pocetni nalog)
		public Customer(int userId, String username, String password, 
				String firstName, String lastName, String gender, Date dateOfBirth, String role) {
			
			super(userId, username, password, firstName, lastName, gender, dateOfBirth, role);	
			this.ordersOfCustomer = new ArrayList<String>();
			this.cartOfCustomerId = -1;
			this.collectedPoints = 0.0;
			this.customerType = "Basic";
		}
	
	
	public ArrayList<String> getOrdersOfCustomer() {
		return ordersOfCustomer;
	}

	public void setOrdersOfCustomer(ArrayList<String> ordersOfCustomer) {
		this.ordersOfCustomer = ordersOfCustomer;
	}

	public int getCartOfCustomerId() {
		return cartOfCustomerId;
	}

	public void setCartOfCustomerId(int cartOfCustomerId) {
		this.cartOfCustomerId = cartOfCustomerId;
	}
	
	public double getCollectedPoints() {
		return collectedPoints;
	}

	public void setCollectedPoints(double collectedPoints) {
		this.collectedPoints = collectedPoints;
	}


	public String getType() {
		return customerType;
	}


	public void setType(String type) {
		this.customerType = type;
	}

	
}
