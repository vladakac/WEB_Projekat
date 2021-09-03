package beans;

import java.util.ArrayList;
import java.util.Date;

public class Customer extends User {

	//Konstruktor koji se poziva pri registraciji (odredjena polja se automatski postavljaju za pocetni nalog)
	public Customer(int userId, String username, String password, String firstName, String lastName, Gender gender,
			Date dateOfBirth, String role) {
		
		super(userId, username, password, firstName, lastName, gender, dateOfBirth, role);	
		this.ordersOfCustomer = new ArrayList<String>();
		this.cartOfCustomerId = -1;
		this.collectedPoints = 0.0;
		this.type = "Basic";
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<String> ordersOfCustomer; // sve dosadasnje porudzbine
	private int cartOfCustomerId; // id korpe 
	private double collectedPoints;
	private String type;
	
	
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

	
}
