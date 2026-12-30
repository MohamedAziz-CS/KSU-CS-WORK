//Mohamed Aziz Khelifi - 446110130 - lab2 - CSC113

import java.util.Scanner;

public class TestR {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);
		Restaurant r1 = new Restaurant("Herfy", 10);
		for (int i = 0; i < 2; i++) {

			System.out.println("Enter id and price: ");
			Order o = new Order(in.nextInt(), in.nextDouble());
			r1.addOrder(o);

		}

		System.out.println(r1);
		in.close();

	}

}
