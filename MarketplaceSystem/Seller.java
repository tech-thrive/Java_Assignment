package MarketplaceSystem;
import java.util.*;
public class Seller {
	private String sellerId;
	private String name;
	private String email;
	private double rating;
	private Catalog catalog;


	public Seller(String sellerId, String name, String email, double rating) {
	this.sellerId = sellerId;
	this.name = name;
	this.email = email;
	this.rating = rating;
	this.catalog = new Catalog(this);
	}


	public String getSellerId() { return sellerId; }
	public String getName() { return name; }
	public String getEmail() { return email; }
	public double getRating() { return rating; }
	public Catalog getCatalog() { return catalog; }


	public void addProduct(Product product) {
	catalog.addProduct(product);
	}


	@Override
	public String toString() {
	return name + " (" + sellerId + ") Rating: " + rating +System.lineSeparator();
	}

}
