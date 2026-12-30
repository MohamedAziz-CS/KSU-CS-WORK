//Mohamed Aziz Khelifi - 446110130 - lab6 - CSC113

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);

		Vitamin vitaminList[] = new Vitamin[3];

		vitaminList[0] = new Biotin(40, 3, 9);
		vitaminList[1] = new Biotin(60, 1, 22);
		vitaminList[2] = new Biotin(20, 4, 10);

		int counter = 0;
		for (int i = 0; i < vitaminList.length; i++)
			if (((Biotin) vitaminList[i]).isExpired(11))
				counter++;

		System.out.println("The number of expired objects is: " + counter);

		double dose =  vitaminList[1].calculateDose(64, 7);

		((Biotin) vitaminList[1]).display();
		System.out.println("The required dose is: " + dose + " per day");

		in.close();
	}

}
