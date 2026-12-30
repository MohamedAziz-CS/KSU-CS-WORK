//Mohamed Aziz Khelifi - 446110130 - lab4 - CSC113

public class Cat extends Pet {

	private double length;

	public Cat(String N, String ON, int A, double L) {
		super(N, ON, A);
		length = L;
	}

	public String toString() {
		return "Cat [length=" + length + ", toString()=" + super.toString() + "]";
	}

	public double feedingAmt() {

		return (1000) + (10 * age);
	}

}
