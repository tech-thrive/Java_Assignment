package MarketplaceSystem;

public class ApparelProduct extends Product{
	private String size;

	public ApparelProduct(String sku, String title, double basePrice, int stock, String size) {
	super(sku, title, basePrice, "Apparel", stock);
	this.size = size;
	}

	@Override
	public double finalPrice() {
	return basePrice * 1.05; // 5% GST for apparel
	}

}
