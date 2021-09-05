package beans;

import java.io.Serializable;
import java.util.ArrayList;

public class Restaurant implements Serializable {

	public Restaurant(int restaurantId, String name, String type,
			String status, int locationId) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.type = type;
		this.status = status;
		this.locationId = locationId;
	}
	
	public Restaurant() {
		
	}
	/**
	 * 
	 */
	private static final long serialVersionUID = 4374218057178115882L;

	enum RestaurantType{
		ITALIAN, CHINESE, GRILL
	}
	
	enum RestaurantStatus{
		OPEN, CLOSED
	}
	
	private int restaurantId;
	private String name;
	private String type;
	private ArrayList<String> articlesId; // lista artikala u restoranu
	private String status;
	private int locationId;
	
	public int getRestaurantId() {
		return restaurantId;
	}
	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public ArrayList<String> getArticlesId() {
		return articlesId;
	}
	public void setArticlesId(ArrayList<String> articlesId) {
		this.articlesId = articlesId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getLocation() {
		return locationId;
	}
	public void setLocation(int locationId) {
		this.locationId = locationId;
	}
	
	
}
