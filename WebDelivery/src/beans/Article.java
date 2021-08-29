package beans;

import java.io.Serializable;

public class Article implements Serializable {

	public Article(int articleId, String name, double price, ArticleType type, String restaurantId, double quantity,
			String description) {
		super();
		this.articleId = articleId;
		this.name = name;
		this.price = price;
		this.type = type;
		this.restaurantId = restaurantId;
		this.quantity = quantity;
		this.description = description;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = -8383284799146397712L;

	enum ArticleType {
		MEAL, DRINK
	}

	private int articleId;
	private String name;
	private double price;
	private ArticleType type;
	private String restaurantId;
	private double quantity; // g / ml
	private String description;
	// slika ..

	public int getArticleId() {
		return articleId;
	}

	public void setArticleId(int articleId) {
		this.articleId = articleId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public ArticleType getType() {
		return type;
	}

	public void setType(ArticleType type) {
		this.type = type;
	}

	public String getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(String restaurantId) {
		this.restaurantId = restaurantId;
	}

	public double getQuantity() {
		return quantity;
	}

	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
