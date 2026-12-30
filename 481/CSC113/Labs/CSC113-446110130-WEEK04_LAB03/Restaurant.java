//Mohamed Aziz Khelifi - 446110130 - lab2 - CSC113

public class Restaurant {

	private String Name;
	private Order orderList[];
	private int numOfOrders;

	public Restaurant(Restaurant r) {

		Name = r.Name;
		numOfOrders = r.numOfOrders;
		orderList = new Order[r.orderList.length];
		for (int i = 0; i < numOfOrders; i++) {
			orderList[i] = r.orderList[i];

		}

	}

	public Restaurant(String name, int size) {

		this.Name = name;
		orderList = new Order[size];
		numOfOrders = 0;

	}

	public boolean addOrder(Order o) {

		if (numOfOrders < orderList.length) {
			orderList[numOfOrders++] = o;
			return true;
		} else
			return false;

	}

	public String toString() {
		String str = "Restaurant: " + Name + "\tNumber Of Orders: " + numOfOrders;
		for (int i = 0; i < numOfOrders; i++)
			str += "\n Order #" + (i + 1) + " " + orderList[i];
		return str;
	}

}
