package beans;

import java.io.Serializable;

public class Article implements Serializable {

	public Article(int articleId, String name, String price, String type, String restaurantId, String quantity,
			String description, String articleImageId) {
		super();
		this.articleId = articleId;
		this.name = name;
		this.price = price;
		this.type = type;
		this.restaurantId = restaurantId;
		this.quantity = quantity;
		this.description = description;
		this.articleImageId = articleImageId;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = -8383284799146397712L;

	enum ArticleType {
		MEAL, DRINK
	}
	
	public Article() {
		
	}
	
	private int articleId;
	private String name;
	private String price;
	private String type;
	private String restaurantId;
	private String quantity; // g / ml
	private String description;
	private boolean flagDeleted;
	private String articleImageId;

	public boolean isFlagDeleted() {
		return flagDeleted;
	}

	public void setFlagDeleted(boolean flagDeleted) {
		this.flagDeleted = flagDeleted;
	}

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

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(String restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getImageId() {
		return articleImageId;
	}

	public void setImageId(String articleImageId) {
		this.articleImageId = articleImageId;
	}
	
	@Override
	public String toString() {
		return String.format(articleId + " " + name + " " + price + " " + type + " " + restaurantId + " " + quantity + " " + description);
	}

	
}
