package beans;

public class CustomerType {

	public CustomerType(Type customerType, double discount, double neededPoints) {
		super();
		this.customerType = customerType;
		this.discount = discount;
		this.neededPoints = neededPoints;
	}

	enum Type {
		GOLD, SILVER, BRONZE
	}

	private Type customerType;
	private double discount;
	private double neededPoints; // za sledeci rank

	public Type getCustomerType() {
		return customerType;
	}

	public void setCustomerType(Type customerType) {
		this.customerType = customerType;
	}

	public double getDiscount() {
		return discount;
	}

	public void setDiscount(double discount) {
		this.discount = discount;
	}

	public double getNeededPoints() {
		return neededPoints;
	}

	public void setNeededPoints(double neededPoints) {
		this.neededPoints = neededPoints;
	}

}
