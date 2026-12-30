
public class Person {

	private String name;
	private int NID, age;

	public Person(String n, int nid, int a) {
		name = n;
		NID = nid;
		age = a;

	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", NID=" + NID + ", age=" + age + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNID() {
		return NID;
	}

	public void setNID(int nID) {
		NID = nID;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}
