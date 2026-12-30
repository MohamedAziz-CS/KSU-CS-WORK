
public class Item {

	private int ID;
	private String Name;
	private double Price;

	public Item(int iD, String name, double price) {

		ID = iD;
		Name = name;
		Price = price;
	}

	@Override
	public String toString() {
		return "Item [ID=" + ID + ", Name=" + Name + ", Price=" + Price + "]";
	}

	public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public double getPrice() {
		return Price;
	}

	public void setPrice(double price) {
		Price = price;
	}

}
