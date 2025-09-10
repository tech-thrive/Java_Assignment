package MarketplaceSystem;
import java.util.*;
public class MarketplaceService {
	private Map<String, Seller> sellers;


	public MarketplaceService() {
	sellers = new HashMap<>();
	}


	public void onboardSeller(Seller seller) { sellers.put(seller.getSellerId(), seller); }


	public void publishCatalog(Seller seller) {
	System.out.println("Publishing catalog for: " + seller);
	for (Product p : seller.getCatalog().getProducts()) {
	System.out.println(p);
	}
	}


	// Method overloading: search
	public List<Product> search(String title) {
	List<Product> result = new ArrayList<>();
	for (Seller s : sellers.values()) {
	for (Product p : s.getCatalog().getProducts()) {
	if (p.getTitle().toLowerCase().contains(title.toLowerCase())) result.add(p);
	}
	}
	return result;
	}


	public List<Product> search(String category, double minPrice, double maxPrice) {
	List<Product> result = new ArrayList<>();
	for (Seller s : sellers.values()) {
	for (Product p : s.getCatalog().getProducts()) {
	double price = p.finalPrice();
	if (p.getCategory().equalsIgnoreCase(category) && price >= minPrice && price <= maxPrice) result.add(p);
	}
	}
	return result;
	}


	public void computeCartTotal(List<Product> cart) {
	double total = 0;
	for (Product p : cart) {
	total += p.finalPrice(); // Polymorphism: apparel vs electronics
	}
	System.out.println("Cart Total: " + total);
	}

}
