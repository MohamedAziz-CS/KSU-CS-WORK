//Mohamed Aziz Khelifi - 446110130 - lab9 - CSC113

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);
		Person[] pList = new Person[3];

		for (int i = 0; i < 2; i++) {
			System.out.println("Enter student info");
			System.out.println("Enter the name: ");
			String n = in.next();

			System.out.println("Enter the national ID: ");
			int NID = in.nextInt();
			System.out.println("Enter the age: ");
			int age = in.nextInt();
			System.out.println("Enter the student ID: ");
			int SID = in.nextInt();
			System.out.println("Enter the Level: ");
			int l = in.nextInt();
			boolean ok = true;
			while (ok) {
				try {
					pList[i] = new Student(n, NID, age, SID, l);
					ok = false;
				} catch (NegativeNumberException e) {
					System.out.println(e.getMessage());
					System.out.println("Try again: ");
					age = in.nextInt();
				}
			}
		}
		System.out.println(pList[0].toString());
		System.out.println(pList[1].toString());
		in.close();
	}

}
