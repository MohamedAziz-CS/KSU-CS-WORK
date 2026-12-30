//Mohamed Aziz Khelifi - 446110130 - lab4 - CSC113

public class TestPet {

	public static void main(String[] args) {

		Pet p = new Pet("poki", "az", 4);
		Cat c = new Cat("cat", "iz", 3, 40);
		Dog d = new Dog("dog", "Jack", 6, 20, 50);
		
		System.out.println(p.toString());
		System.out.println(c.toString());
		System.out.println(d.toString());
		
		System.out.println(c.feedingAmt());
		System.out.println(d.feedingAmt());



		

	}

}
