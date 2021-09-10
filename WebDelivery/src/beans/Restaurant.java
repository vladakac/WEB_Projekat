package beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Restaurant implements Serializable {

	public Restaurant(int restaurantId, String name, String type, String status, String managerId, Location location, String openTime,
			String closeTime, String imageId, List<Comment> comments) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.type = type;
		this.status = status;
		this.location = location;
		this.managerId = managerId;
		this.openTime = openTime;
		this.closeTime = closeTime;
		this.imageId = imageId;
		this.comments = comments;

	}

	public Restaurant(int restaurantId, String name, String type, String status) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.type = type;
		this.status = status;

	}

	public Restaurant() {

	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 4374218057178115882L;

	enum RestaurantType {
		ITALIAN, CHINESE, GRILL
	}

	enum RestaurantStatus {
		OPEN, CLOSED
	}

	private int restaurantId;
	private String name;
	private String type;
	private ArrayList<Article> articles; // lista artikala u restoranu
	private String status;
	public Location location;
	private String managerId;
	private String openTime;
	private String closeTime;
	private List<Comment> comments;
	private boolean flagDeleted;
	private String imageId;

	
	public String getImageId() {
		return imageId;
	}

	public void setImageId(String imageId) {
		this.imageId = imageId;
	}

	public boolean isFlagDeleted() {
		return flagDeleted;
	}

	public void setFlagDeleted(boolean flagDeleted) {
		this.flagDeleted = flagDeleted;
	}

	public List<Comment> getComments() {
		return comments;
	}

	public void setComments(List<Comment> comments) {
		this.comments = comments;
	}

	public String getOpenTime() {
		return openTime;
	}

	public void setOpenTime(String openTime) {
		this.openTime = openTime;
	}

	public String getCloseTime() {
		return closeTime;
	}

	public void setCloseTime(String closeTime) {
		this.closeTime = closeTime;
	}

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

	public ArrayList<Article> getArticles() {
		return articles;
	}

	public void setArticles(ArrayList<Article> articles) {
		this.articles = articles;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Location getLocation() {
		return location;
	}

	public String getManagerId() {
		return managerId;
	}

	public void setManagerId(String managerId) {
		this.managerId = managerId;
	}
	
	public void setLocation(Location location) {
		this.location = location;
	}

	@Override
	public String toString() {
		return String.format("Naziv: " + name + " " + type + " " + openTime + " - " + closeTime + location.getAddress()
				+ " " + location.getLatitude() + " " + location.getLongitude() + "     Artikli: " + articles + " Slika: " + imageId);
	}

	

}
