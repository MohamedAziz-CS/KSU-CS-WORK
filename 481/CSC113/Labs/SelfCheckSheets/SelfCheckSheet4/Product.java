import java.io.Serializable;

public class Product implements Serializable {
	private int pNum;
	private String name;
	private int quantity;
	private Date expDate;

	public Product(int pNum, String name, int quantity, Date expDate) {

		this.pNum = pNum;
		this.name = name;
		this.quantity = quantity;
		this.expDate = new Date(expDate);
	}

	@Override
	public String toString() {
		return "Product [pNum=" + pNum + ", name=" + name + ", quantity=" + quantity + ", expDate=" + expDate + "]";
	}

	public int getpNum() {
		return pNum;
	}

	public void setpNum(int pNum) {
		this.pNum = pNum;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		if (quantity >= 0) {
			this.quantity = quantity;
		} else
			this.quantity = 0;
	}

	public Date getExpDate() {
		return expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

}
