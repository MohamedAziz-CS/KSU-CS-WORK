
public class Garden {
	private int numOfPlant;
	private Plant[] plants;

	public Garden(int size) {
		plants = new Plant[size];
		numOfPlant = 0;
	}

	public void add(Plant p) {
		if (numOfPlant < plants.length) {
			if (p instanceof Crop)
				plants[numOfPlant++] = new Crop((Crop) p);
			else if (p instanceof Decorative)
				plants[numOfPlant++] = new Decorative((Decorative) p);
		}
	}

	public boolean remove(int loc) {
		boolean r = false;

		if (plants[loc] != null) {
			plants[loc] = plants[numOfPlant - 1];
			plants[numOfPlant - 1] = null;
			numOfPlant--;
			r = true;
		}
		return r;

	}

	public String HarvestAllCrops(int amount) {
		String h = "";

		for (int i = 0; i < numOfPlant; i++) {
			if(plants[i] instanceof Crop)
			h += plants[i].toString() + "\nThe amount of harvest collected: " + ((Crop) plants[i]).Harvest(amount)
					+ "\n";

		}
		return h;
	}

	public String report() {
		String h = "";
		for (int i = 0; i < numOfPlant; i++) {
			h += plants[i].toString() + "\n";
			if (plants[i].isDead()) {
				this.remove(i);
				i--;
			}
				
		}
		return h;

	}
}
