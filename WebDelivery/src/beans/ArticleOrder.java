package beans;

public class ArticleOrder {
	
	public String name;
	public int amount;
	public double priceSum;
	
	public ArticleOrder() {
		
	}
	
	public ArticleOrder(String name, int amount, double priceSum) {
		this.name = name;
		this.amount = amount;
		this.priceSum = priceSum;
	}

}
