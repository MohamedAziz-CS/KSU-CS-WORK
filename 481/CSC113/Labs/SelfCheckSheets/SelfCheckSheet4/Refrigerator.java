import java.util.Arrays;
import java.io.*;

public class Refrigerator {

	private int ID;
	private String company;
	private int numOfProducts;
	private Product productlist[];
	private Object object;

	public Refrigerator(int ID, String company, int size) {

		this.ID = ID;
		this.company = company;
		this.productlist = new Product[size];
		this.numOfProducts = 0;

	}

	public boolean AddProduct(Product p) {
		if (numOfProducts < productlist.length) {
			productlist[numOfProducts++] = p;
			return true;
		} else
			return false;
	}

	public Product[] Discard(Date today) {
		int count = 0;
		int montht = 0;

		try {

			montht = Integer.parseInt(today.getMonth());

		} catch (Exception e) {
			System.out.println("invalid month");
			return null;
		}

		for (int i = 0; i < numOfProducts; i++) {
			if (Integer.parseInt(productlist[i].getExpDate().getMonth()) > montht) {
				count++;
			}
		}
		Product arr[] = new Product[count];
		for (int i = 0, j = 0; i < numOfProducts; i++) {
			if (Integer.parseInt(productlist[i].getExpDate().getMonth()) > montht) {
				arr[j] = productlist[i];
				j++;
			}
		}
		for (int i = 0; i < numOfProducts; i++) {
			if (Integer.parseInt(productlist[i].getExpDate().getMonth()) > montht) {
				productlist[i] = productlist[numOfProducts - 1];
				productlist[numOfProducts - 1] = null;
				numOfProducts--;
				i--;
			}

		}
		return arr;

	}

	public boolean RemoveAmount(int index, int amount) throws ArrayIndexOutOfBoundsException {

		if (index < 0 || index >= numOfProducts) {
			throw new ArrayIndexOutOfBoundsException("invalid index");

		}

		if (amount <= productlist[index].getQuantity())

		{
			productlist[index].setQuantity(productlist[index].getQuantity() - amount);
			return true;
		} else {
			System.out.println("Invalid amount!");
			return false;
		}
	}

	public void PrintWarningMsg() {

		for (int i = 0; i < numOfProducts; i++) {
			if (productlist[i].getQuantity() < 3)
				System.out.println(productlist[i].toString());
		}
	}

	public void saveProduct(String fname, int amount) {

		File f = new File(fname);
		try {
			FileOutputStream fos = new FileOutputStream(f);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			for (int i = 0; i < numOfProducts; i++) {
				if (productlist[i].getQuantity() >= amount)
					oos.writeObject(productlist[i]);
			}
			oos.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Override
	public String toString() {
		return "Refrigerator [ID=" + ID + ", company=" + company + ", numOfProducts=" + numOfProducts + ", productlist="
				+ Arrays.toString(productlist) + "]";
	}

}
