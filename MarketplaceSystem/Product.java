package MarketplaceSystem;

public abstract class Product {
	protected String sku;
	protected String title;
	protected double basePrice;
	protected String category;
	protected int stock;


	public Product(String sku, String title, double basePrice, String category, int stock) {
	this.sku = sku;
	this.title = title;
	this.basePrice = basePrice;
	this.category = category;
	this.stock = stock;
	}


	public String getSku() { return sku; }
	public String getTitle() { return title; }
	public double getBasePrice() { return basePrice; }
	public String getCategory() { return category; }
	public int getStock() { return stock; }


	// Encapsulation: controlled updates
	public void updateStock(int quantity) { if (quantity >= 0) this.stock = quantity; }
	public void updatePrice(double price) { if (price > 0) this.basePrice = price; }


	public abstract double finalPrice(); // Overridden in subclasses


	@Override
	public String toString() {
	return title + " [" + sku + "] Price: " + finalPrice() + " Stock: " + stock +System.lineSeparator();
	}

}
