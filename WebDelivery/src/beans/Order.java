package beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class Order implements Serializable {

	public Order(int orderId, ArrayList<ArticleOrder> articles, int restaurantId, Date orderTime, double priceOverall,
			int customerId, OrderStatus status) {
		super();
		this.orderId = orderId;
		this.articles = articles;
		this.restaurantId = restaurantId;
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
		PROCESSING, IN_PREPARATION, WAITING_FOR_DELIVERY, IN_TRANSPORT, DELIVERED, CANCELED
	}

	private int orderId; // maks 10 karaktera namestiti
	private ArrayList<ArticleOrder> articles; // lista id artikala
	private int restaurantId; // iz kojeg je poruceno
	private Date orderTime;
	private double priceOverall;
	private int customerId;
	private OrderStatus status;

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

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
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

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

}
