import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		College CCIS = new College("KSU", 4);
		CCIS.addDepartment(new Department("Computer", 90, 10));
		CCIS.addDepartment(new Department("Science", 300, 10));
		CCIS.getDepts()[0].addInstructor(new Instructor("Ahmed", "111"));
		CCIS.getDepts()[0].addInstructor(new Instructor("John", "222"));
		CCIS.getDepts()[0].addInstructor(new Instructor("Aziz", "333"));
		CCIS.getDepts()[1].addInstructor(new Instructor("JoJo", "0111"));
		CCIS.getDepts()[1].addInstructor(new Instructor("Rem", "0222"));
		CCIS.getDepts()[1].addInstructor(new Instructor("Ram", "0333"));
		System.out.println(CCIS);
		int option = 0;
		do {
			System.out.println("1- Add the department you want to add");
			System.out.println("2- Delete a department from the CCIS");
			System.out.println("3- Display the number of students");
			System.out.println("4- The number of students in CCIS");
			System.out.println("5- See which departments have more student than the 20");
			System.out.println("6- Exit");
			System.out.print("Enter your option: ");
			option = in.nextInt();

			switch (option) {
			case 1:
				System.out.println("");
				System.out.println("Enter the department name: ");
				String name = in.next();
				System.out.println("Enter the number of students: ");
				int numS = in.nextInt();
				System.out.println("Enter the number of instructors: ");
				int numI = in.nextInt();
				CCIS.addDepartment(new Department(name, numS, numI));
				break;
			case 2:
				System.out.println("what department you want to delete? ");
				String n = in.next();
				if (CCIS.removeDepartment(n)) {
					System.out.println("Department deleted succesfully.");
				} else {
					System.out.println("Department didnt get deleted.");
				}
				break;
			case 3:
				System.out.println("Enter name of a department to see the number of students: ");
				String nameD = in.next();
				if (CCIS.searchDepartment(nameD) == -1) {
					System.out.println("Wrong name.");
				} else {
					System.out.println(CCIS.getDepts()[CCIS.searchDepartment(nameD)].getNumOfStudents());
				}
				break;
			case 4:
				System.out.println("Number of students in CCIS: " + CCIS.sumofStudent());
				break;
			case 5:

				Department arr[] = CCIS.arrayOfDept(20);
				for (int i = 0; i < arr.length; i++) {
					if (arr[i] == null)
						continue;
					System.out.println(arr[i].toString());
				}
				break;
			case 6:
				System.out.println("Goodbye!");
				break;
			default:
				System.out.println("Wrong option, try again!");
				break;
			}
		} while (option != 6);

		in.close();
		System.exit(0);
	}

}
