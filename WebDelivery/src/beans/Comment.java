package beans;

import java.io.Serializable;

public class Comment implements Serializable {

	public Comment(int commentId, int customerId, int restaurantId, String comment, String grade, boolean approved) {
		super();
		this.commentId = commentId;
		this.customerId = customerId;
		this.restaurantId = restaurantId;
		this.comment = comment;
		this.grade = grade;
		this.approved = approved;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = -964071664751294847L;
	
	private int commentId;
	private int customerId; 
	private int restaurantId;
	private String comment;
	private String grade;
	private boolean approved;
	private boolean flagDeleted;

	public Comment () {
		
	}
	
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

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public int getCommentId() {
		return commentId;
	}

	public void setCommentId(int commentId) {
		this.commentId = commentId;
	}

	public boolean isApproved() {
		return approved;
	}

	public void setApproved(boolean approved) {
		this.approved = approved;
	}

	public boolean isFlagDeleted() {
		return flagDeleted;
	}

	public void setFlagDeleted(boolean flagDeleted) {
		this.flagDeleted = flagDeleted;
	}

}
