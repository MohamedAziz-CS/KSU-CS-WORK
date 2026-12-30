
public class Pastry {
	protected String name, flavor;
	protected char size;
	private int id;

	public Pastry(String name, String flavor, char size, int id) {
		super();
		this.name = name;
		this.flavor = flavor;
		this.size = size;
		this.id = id;
	}

	public String toString() {
		return "Pastry [name=" + name + ", flavor=" + flavor + ", size=" + size + ", id=" + id + "]";
	}

	public double calculatePrice() {
		return 0.0;
	}

}
