package beans;

import java.io.Serializable;
import java.util.ArrayList;

public class Restaurant implements Serializable {

	public Restaurant(int restaurantId, String name, RestaurantType type, ArrayList<String> articlesId,
			RestaurantStatus status, Location location) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.type = type;
		this.articlesId = articlesId;
		this.status = status;
		this.location = location;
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
	private RestaurantType type;
	private ArrayList<String> articlesId; // lista artikala u restoranu
	private RestaurantStatus status;
	private Location location;
	// private SLIKA? ;
	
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
	public RestaurantType getType() {
		return type;
	}
	public void setType(RestaurantType type) {
		this.type = type;
	}
	public ArrayList<String> getArticlesId() {
		return articlesId;
	}
	public void setArticlesId(ArrayList<String> articlesId) {
		this.articlesId = articlesId;
	}
	public RestaurantStatus getStatus() {
		return status;
	}
	public void setStatus(RestaurantStatus status) {
		this.status = status;
	}
	public Location getLocation() {
		return location;
	}
	public void setLocation(Location location) {
		this.location = location;
	}
	
	
}
