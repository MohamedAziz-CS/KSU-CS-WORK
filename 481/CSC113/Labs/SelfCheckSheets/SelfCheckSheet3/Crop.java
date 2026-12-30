
public class Crop extends Plant {
	private int remainingHarvests;

	public Crop(String id, String name, int age, int RH) {
		super(id, name, age);
		this.remainingHarvests = RH;
	}

	public Crop(Crop p) {
		super(p);
		this.remainingHarvests = p.remainingHarvests;

	}

	public int Harvest(int amount) {
		if (amount <= remainingHarvests) {
			remainingHarvests -= amount;
			return amount;
		} else {
			int a = remainingHarvests;
			remainingHarvests = 0;
			return a;
		}

	}

	public boolean isDead() {
		return remainingHarvests <= 0;
	}

	@Override
	public String toString() {
		return super.toString() + " Crop [remainingHarvests=" + remainingHarvests + "]";
	}

}
