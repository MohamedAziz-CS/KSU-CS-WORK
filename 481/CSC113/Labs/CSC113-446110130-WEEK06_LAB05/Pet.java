//Mohamed Aziz Khelifi - 446110130 - lab5 - CSC113

public abstract class  Pet {

	protected String name, ownerName;
	protected int age;

	public Pet(String name, String ownerName, int age) {

		this.name = name;
		this.ownerName = ownerName;
		this.age = age;

	}

	public String toString() {
		return "Pet [name=" + name + ", ownerName=" + ownerName + ", age=" + age + "]";
	}
	
	public abstract double  feedingAmt();


}
