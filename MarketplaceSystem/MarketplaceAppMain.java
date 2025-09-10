package MarketplaceSystem;
import java.util.*;
public class MarketplaceAppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MarketplaceService service = new MarketplaceService();


		// Onboard sellers
		Seller s1 = new Seller("S001", "Alice's Store", "alice@market.com", 4.5);
		Seller s2 = new Seller("S002", "Bob's Electronics", "bob@market.com", 4.8);


		service.onboardSeller(s1);
		service.onboardSeller(s2);


		// Add products
		Product p1 = new ApparelProduct("A1001", "T-Shirt", 500, 50, "M");
		Product p2 = new ApparelProduct("A1002", "Jeans", 1200, 30, "L");
		Product p3 = new ElectronicProduct("E2001", "Smartphone", 15000, 20, 24);
		Product p4 = new ElectronicProduct("E2002", "Laptop", 55000, 10, 12);


		s1.addProduct(p1);
		s1.addProduct(p2);
		s2.addProduct(p3);
		s2.addProduct(p4);


		// Publish catalogs
		service.publishCatalog(s1);
		service.publishCatalog(s2);


		// Search by title
		System.out.println("Search: 'shirt'");
		for (Product p : service.search("shirt")) {
		System.out.println(p);

		}


		// Search by category + price range
		System.out.println("Search Electronics 10000-60000");
		for (Product p : service.search("Electronics", 10000, 60000)) {
		System.out.println(p);
		}


		// Cart total (Polymorphism)
		List<Product> cart = new ArrayList<>();
		cart.add(p1);
		cart.add(p3);
		service.computeCartTotal(cart);
		}

	}


