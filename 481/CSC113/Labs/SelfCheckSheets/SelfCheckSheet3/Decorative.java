
public class Decorative extends Plant {

	private String color;

	public Decorative(String id, String name, int age, String c) {
		super(id, name, age);
		this.color = c;
	}

	public Decorative(Decorative p) {
		super(p);
		this.color = p.color;
	}

	public boolean isDead() {
		return ageInWeek > 24;
	}

	@Override
	public String toString() {
		return super.toString() + " Decorative [color=" + color + "]";
	}

}
