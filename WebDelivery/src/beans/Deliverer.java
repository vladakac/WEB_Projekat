package beans;

import java.util.ArrayList;
import java.util.Date;

public class Deliverer extends User {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public ArrayList<String> ordersToDeliver;
	
	public Deliverer() {		
		super();
	}
	
	public Deliverer(int userId, String username, String password, 
			String firstName, String lastName, String gender, Date dateOfBirth, String role, ArrayList<String> ordersToDeliver) {
		
		super(userId, username, password, firstName, lastName, gender, dateOfBirth, role);	
		this.ordersToDeliver = ordersToDeliver;

	}
	
	

}
