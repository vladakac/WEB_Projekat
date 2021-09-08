package beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class User implements Serializable {
	
	public User() {
		this.userId = 0;
		this.username = "";
		this.password = "";
		this.firstName = "";
		this.lastName = "";
		this.gender = "";
		this.dateOfBirth = null;
		this.role = "";
	}

	public User(int userId, String username, String password, String firstName, String lastName, String gender,
			Date dateOfBirth, String role) {
		super();
		this.userId = userId;
		this.username = username;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.gender = gender;
		this.dateOfBirth = dateOfBirth;
		this.role = role;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = -885311480803574841L;

	public int userId;
	public String username;
	public String password;
	private String firstName;
	private String lastName;
	private String gender;
	private Date dateOfBirth;
	private String role;	
	//private int restaurantId; // MENADZER samo
	//private ArrayList<String> ordersToDelivery; // DOSTAVLJAC samo; sve porudzbine za dostavljanje - lista id artikala
	
	private CustomerType type;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Date getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

/*
	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public ArrayList<String> getOrdersToDelivery() {
		return ordersToDelivery;
	}

	public void setOrdersToDelivery(ArrayList<String> ordersToDelivery) {
		this.ordersToDelivery = ordersToDelivery;
	}


	public CustomerType getType() {
		return type;
	}

	public void setType(CustomerType type) {
		this.type = type;
	}
	
	*/

}
