
public abstract class Plant {

	private String plantId, name;
	protected int ageInWeek;

	public Plant(String id, String name, int age) {

		this.plantId = id;
		this.name = name;
		this.ageInWeek = age;
	}
	public Plant(Plant p) {
		this(p.plantId,p.name,p.ageInWeek);
	}

	public String getPlantId() {
		return plantId;
	}

	public void setPlantId(String plantId) {
		this.plantId = plantId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAgeInWeek() {
		return ageInWeek;
	}

	public void setAgeInWeek(int ageInWeek) {
		this.ageInWeek = ageInWeek;
	}

	public abstract boolean isDead();

	@Override
	public String toString() {
		return "Plant [plantId=" + plantId + ", name=" + name + ", ageInWeek=" + ageInWeek + "]";
	}

}
