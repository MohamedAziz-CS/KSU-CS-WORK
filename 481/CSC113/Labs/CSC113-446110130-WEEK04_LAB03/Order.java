//Mohamed Aziz Khelifi - 446110130 - lab2 - CSC113
public class Order {

	private int id;
	private double price;

	public Order(int id, double price) {

		this.id = id;
		this.price = price;

	}

	public Order(Order o) {

		id = o.id;
		price = o.price;
	}

	public String toString() {
		return "Order [id=" + id + ", price=" + price + "]";
	}

}
