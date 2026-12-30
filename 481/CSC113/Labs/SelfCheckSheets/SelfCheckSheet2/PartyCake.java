
public class PartyCake extends Pastry {
	private int numOfTiers;

	public PartyCake(String name, String flavor, char size, int id, int numOfTiers) {
		super(name, flavor, size, id);
		this.numOfTiers = numOfTiers;
	}

	@Override
	public String toString() {
		return super.toString() + " PartyCake [numOfTiers=" + numOfTiers + "]";
	}

	public double calculatePrice() {
		double price = 0;
		switch (size) {
		case 'S':
			price += 120;
			break;
		case 'M':
			price += 200;
			break;
		case 'L':
			price += 350;
			break;
		default:
			System.out.println("Wrong size!"); // little problem
			break;
		}

		price += (numOfTiers - 1) * 75;
		return price;
	}
}
