package MarketplaceSystem;
import java.util.*;
public class Catalog {
	private Seller owner;
	private List<Product> products;


	public Catalog(Seller owner) {
	this.owner = owner;
	this.products = new ArrayList<>();
	}


	public void addProduct(Product product) { products.add(product); }
	public List<Product> getProducts() { return products; }


	public void bulkUpdatePrice(double factor) {
	for (Product p : products) {
	p.updatePrice(p.getBasePrice() * factor);
	}
	}


	public List<Product> filterByCategory(String category) {
	List<Product> result = new ArrayList<>();
	for (Product p : products) {
	if (p.getCategory().equalsIgnoreCase(category)) result.add(p);
	}
	return result;
	}

}
