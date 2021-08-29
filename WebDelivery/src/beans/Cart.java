package beans;

import java.io.Serializable;
import java.util.ArrayList;

public class Cart implements Serializable {

	public Cart(int cartId, ArrayList<String> articlesId, int customerId, double priceOverall) {
		super();
		this.cartId = cartId;
		this.articlesId = articlesId;
		this.customerId = customerId;
		this.priceOverall = priceOverall;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 815558339623811249L;

	private int cartId;
	private ArrayList<String> articlesId;
	private int customerId; // cija je korpa
	private double priceOverall;
	
	public int getCartId() {
		return cartId;
	}

	public void setCartId(int cartId) {
		this.cartId = cartId;
	}

	public ArrayList<String> getArticlesId() {
		return articlesId;
	}

	public void setArticlesId(ArrayList<String> articlesId) {
		this.articlesId = articlesId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public double getPriceOverall() {
		return priceOverall;
	}

	public void setPriceOverall(double priceOverall) {
		this.priceOverall = priceOverall;
	}

}
