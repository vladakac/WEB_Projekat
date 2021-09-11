package beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class Order implements Serializable {

	public Order(int orderId, ArrayList<ArticleOrder> articles, Restaurant restaurant, Date orderTime, double priceOverall,
			int customerId, String status) {
		super();
		this.orderId = orderId;
		this.articles = articles;
		this.restaurant = restaurant;
		this.orderTime = orderTime;
		this.priceOverall = priceOverall;
		this.customerId = customerId;
		this.status = status;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 866877980615668456L;

	enum OrderStatus {
		PROCESSING, IN_PREPARATION, WAITING_FOR_DELIVERER, IN_TRANSPORT, DELIVERED, CANCELED
	}

	private int orderId; // maks 10 karaktera namestiti
	private ArrayList<ArticleOrder> articles; // lista id artikala
	private Restaurant restaurant; // iz kojeg je poruceno
	private Date orderTime;
	private double priceOverall;
	private int customerId;
	private String status;

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public ArrayList<ArticleOrder> getArticles() {
		return articles;
	}

	public void setArticlesId(ArrayList<ArticleOrder> articles) {
		this.articles = articles;
	}

	public Restaurant getRestaurant() {
		return restaurant;
	}

	public void setRestaurant(Restaurant restaurant) {
		this.restaurant = restaurant;
	}

	public Date getOrderTime() {
		return orderTime;
	}

	public void setOrderTime(Date orderTime) {
		this.orderTime = orderTime;
	}

	public double getPriceOverall() {
		return priceOverall;
	}

	public void setPriceOverall(double priceOverall) {
		this.priceOverall = priceOverall;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", articles=" + articles + ", restaurantId=" + restaurant
				+ ", orderTime=" + orderTime + ", priceOverall=" + priceOverall + ", customerId=" + customerId
				+ ", status=" + status + "]";
	}

	
}
