
public class product {

	private int productID;
	private String name;
	private double price;

	public product(int id, String n, double p) {

		productID = id;
		name = n;
		price = p;

	}

	public String toString() {
		return "product [productID=" + productID + ", product name=" + name + ", price=" + price + "]";
	}

	public int getProductID() {
		return productID;
	}

	public void setProductID(int productID) {
		this.productID = productID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

}
