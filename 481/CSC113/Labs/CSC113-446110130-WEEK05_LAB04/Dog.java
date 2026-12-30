//Mohamed Aziz Khelifi - 446110130 - lab4 - CSC113

public class Dog extends Pet {

	private double height, weight;

	public Dog(String N, String ON, int A, double h, double w) {
		super(N, ON, A);
		height = h;
		weight = w;
	}

	
	public String toString() {
		return "Dog [height=" + height + ", weight=" + weight + ", toString()=" + super.toString() + "]";
	}

	public double feedingAmt() {

		return (100 * weight);
	}

}
