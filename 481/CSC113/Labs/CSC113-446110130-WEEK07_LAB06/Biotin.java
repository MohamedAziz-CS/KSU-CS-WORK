//Mohamed Aziz Khelifi - 446110130 - lab6 - CSC113

public class Biotin extends FoodSupplement implements Vitamin {

	public Biotin(int str, int use, int expDate) {
		super(str, use, expDate);
	}

	public double calculateDose(int weight, int num) {

		return (double) (strength * usage * num) / weight;
	}

	public boolean isExpired(int today) {

		if (this.getExpirationDate() < today)
			return true;
		else
			return false;

	}

	public void display() {

		System.out.println("Strength=" + strength + ", usage=" + usage + ", expirationDate=" + expirationDate);

	}

}
