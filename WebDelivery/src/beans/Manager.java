package beans;

import java.util.ArrayList;
import java.util.Date;

public class Manager extends User {
	
	public int restaurantId;
	
	public Manager() {
		
	}
	
	public Manager(int userId, String username, String password, 
			String firstName, String lastName, String gender, Date dateOfBirth, String role, int restaurantId) {
		
		super(userId, username, password, firstName, lastName, gender, dateOfBirth, role);	
		this.restaurantId = restaurantId;

	}

}
