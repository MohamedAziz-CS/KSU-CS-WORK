
public class CupCake extends Pastry {
	private boolean withFruit;

	public CupCake(String name, String flavor, char size, int id, boolean withFruit) {
		super(name, flavor, size, id);
		this.withFruit = withFruit;
	}

	@Override
	public String toString() {
		return super.toString() + " CupCake [withFruit=" + withFruit + "]";
	}

	public double calculatePrice() {
		double price = 0;
		switch (size) {
		case 'S':
			price += 6;
			break;
		case 'M':
			price += 10;
			break;
		case 'L':
			price += 12;
			break;
		default:
			System.out.println("Wrong size!");
			break;
		}

		if (withFruit)
			price += 3;
		return price;
	}

}
