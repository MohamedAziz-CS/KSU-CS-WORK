//Mohamed Aziz Khelifi - 446110130 - lab11 - CSC113

import java.io.Serializable;

public class Chocolate implements Serializable {
	private String type;
	private int quantity;

	public Chocolate(String type, int quantity) {

		this.type = type;
		this.quantity = quantity;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

}
