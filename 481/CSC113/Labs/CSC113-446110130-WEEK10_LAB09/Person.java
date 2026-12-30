//Mohamed Aziz Khelifi - 446110130 - lab9 - CSC113

public class Person {

	private String name;
	private int NID, age;

	public Person(String n, int nid, int a) throws NegativeNumberException {
		name = n;
		NID = nid;
		if (a < 0)
			throw new NegativeNumberException("Age can not be negative!");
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
