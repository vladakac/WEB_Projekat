package beans;

import java.util.ArrayList;
import java.util.Date;

public class Manager extends User {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public int restaurantId;
	
	public Manager() {
		super();
	}
	
	public Manager(int userId, String username, String password, 
			String firstName, String lastName, String gender, Date dateOfBirth, String role, int restaurantId) {
		
		super(userId, username, password, firstName, lastName, gender, dateOfBirth, role);	
		this.restaurantId = restaurantId;

	}

}
