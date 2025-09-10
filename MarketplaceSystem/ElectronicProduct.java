package MarketplaceSystem;

public class ElectronicProduct extends Product{
	private int warrantyMonths;


	public ElectronicProduct(String sku, String title, double basePrice, int stock, int warrantyMonths) {
	super(sku, title, basePrice, "Electronics", stock);
	this.warrantyMonths = warrantyMonths;
	}


	@Override
	public double finalPrice() {
	return basePrice * 1.18; // 18% GST for electronics
	}

}
