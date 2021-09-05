package beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class User implements Serializable {

	public User(int userId, String username, String password, String firstName, String lastName, Gender gender,
			Date dateOfBirth, Role role, ArrayList<String> ordersOfCustomer, int cartOfCustomerId, int restaurantId,
			ArrayList<String> ordersToDelivery, double collectedPoints, CustomerType type) {
		super();
		this.userId = userId;
		this.username = username;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.gender = gender;
		this.dateOfBirth = dateOfBirth;
		this.role = role;
		this.ordersOfCustomer = ordersOfCustomer;
		this.cartOfCustomerId = cartOfCustomerId;
		this.restaurantId = restaurantId;
		this.ordersToDelivery = ordersToDelivery;
		this.collectedPoints = collectedPoints;
		this.type = type;
	}
	
	public User() {
		
	}
	
	public User(int userId, String firstName, String lastName) {
		this.userId = userId;
		this.firstName = firstName;
		this.lastName = lastName;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = -885311480803574841L;

	enum Gender {
		MALE, FEMALE
	}

	enum Role {
		ADMINISTRATOR, MANAGER, DELIVERER, CUSTOMER
	}

	private int userId;
	private String username;
	private String password;
	private String firstName;
	private String lastName;
	private Gender gender;
	private Date dateOfBirth;
	private Role role;
	private ArrayList<String> ordersOfCustomer; // KUPAC samo; sve dosadasnje porudzbine
	private int cartOfCustomerId; // KUPAC samo; id korpe
	private int restaurantId; // MENADZER samo
	private ArrayList<String> ordersToDelivery; // DOSTAVLJAC samo; sve porudzbine za dostavljanje - lista id artikala
	private double collectedPoints;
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

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public Date getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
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

	public double getCollectedPoints() {
		return collectedPoints;
	}

	public void setCollectedPoints(double collectedPoints) {
		this.collectedPoints = collectedPoints;
	}

	public CustomerType getType() {
		return type;
	}

	public void setType(CustomerType type) {
		this.type = type;
	}

}
