
public class Order {
	private String name;
	private int numOfPastreis;
	private Pastry[] pastryList;

	public Order(String name, int size) {
		this.name = name;
		pastryList = new Pastry[size];
		this.numOfPastreis = 0;
	}

	public boolean addPastry(Pastry p) {
		if (numOfPastreis < pastryList.length) {
			pastryList[numOfPastreis++] = p;
			return true;
		} else
			return false;
	}

	public double getTotalCost() {
		double total = 0;
		for (int i = 0; i < numOfPastreis; i++) {
			if (pastryList[i] != null)
				total += pastryList[i].calculatePrice();
		}
		return total;
	}

	public int countPastry(String className) {
		int count = 0;
		for (int i = 0; i < numOfPastreis; i++) {
			if (pastryList[i].getClass().getName().equals(className))
				count++;
		}
		return count;

	}

	public Pastry[] getCupCake(String flavor) {
		Pastry[] arr = null;
		int size = 0;
		for (int i = 0; i < numOfPastreis; i++) {
			if (pastryList[i] instanceof CupCake && pastryList[i].flavor.equalsIgnoreCase(flavor)) {
				size++;
			}

		}
		arr = new Pastry[size];

		for (int i = 0, j = 0; i < numOfPastreis; i++) {
			if (pastryList[i] instanceof CupCake && pastryList[i].flavor.equalsIgnoreCase(flavor)) {
				arr[j] = pastryList[i];
				j++;
			}
		}
		return arr;
	}

	public void displayAll() {

		for (int i = 0; i < numOfPastreis; i++) {
			System.out.println(pastryList[i].toString());

		}
	}
}
