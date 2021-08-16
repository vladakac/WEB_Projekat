package beans;

import java.io.Serializable;

public class Comment implements Serializable {

	public Comment(int customerId, int restaurantId, String comment, Grade grade) {
		super();
		this.customerId = customerId;
		this.restaurantId = restaurantId;
		this.comment = comment;
		this.grade = grade;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = -964071664751294847L;

	enum Grade {
		ONE, TWO, THREE, FOUR, FIVE
	}

	private int customerId; // kupac porudzbine koji je ostavio komentar
	private int restaurantId;
	private String comment;
	private Grade grade;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Grade getGrade() {
		return grade;
	}

	public void setGrade(Grade grade) {
		this.grade = grade;
	}

}
