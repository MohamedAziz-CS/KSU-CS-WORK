
public class Instructor {

	private String name, id;

	public Instructor(String name, String idNum) {
		this.name = name;
		id = idNum;
	}

	@Override
	public String toString() {
		return "Instructor [name=" + name + ", id=" + id + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

}
