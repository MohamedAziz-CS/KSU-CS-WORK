import java.util.InputMismatchException;
import java.util.Scanner;

public class TestRefrigerator {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		Refrigerator ref = new Refrigerator(50301, "LG", 30);

		int option = 0;
		do {
			System.out.println("1- Add a new Product");
			System.out.println("2- enter the date today to remove expired items");
			System.out.println("3- Remove a specific amount from a specific product");
			System.out.println("4- Print warning messages for all products that have quantity <3");
			System.out.println("5- Exit");

			System.out.print("Enter your option: ");
			option = in.nextInt();

			switch (option) {
			case 1:
				System.out.println("Enter product number: ");
				boolean right = true;
				int pNum = 0;
				while (right) {
					try {
						pNum = in.nextInt();

						right = false;
					} catch (InputMismatchException e) {
						System.out.println("Invalid input! \ntry again: ");
						in.next();
					}
				}

				System.out.println("Enter product name: ");
				String n = in.next();
				System.out.println("Enter quantity: ");
				int q = in.nextInt();
				System.out.println("Enter exparition date (day month year): ");
				String day = in.next();
				String month = in.next();
				String year = in.next();
				boolean suc = ref.AddProduct(new Product(pNum, n, q, new Date(day, month, year)));
				if (suc) {
					System.out.println("Adding was succesful!");
				} else {
					System.out.println("Adding failure.");
				}
				break;
			case 2:
				System.out.println("What is the date for today? (day month year): ");
				day = in.next();
				month = in.next();
				year = in.next();
				Product arr[] = ref.Discard(new Date(day, month, year));
				if (arr == null) {

				} else if (arr.length == 0) {
					System.out.println("Nothing expired.");
				} else {
					for (int i = 0; i < arr.length; i++) {
						System.out.println(arr[i].toString());
					}
				}
				break;
			case 3:
				right = true;
				while (right) {
					try {
						System.out.println("Enter index for a product you want to remove: ");
						right = true;
						int index = in.nextInt();
						System.out.println("Enter amount to remove: ");
						int amount = in.nextInt();
						if (ref.RemoveAmount(index, amount))
							System.out.println("Removed succesfully");
						right = false;
					} catch (ArrayIndexOutOfBoundsException e) {
						System.out.println("Invalid index! \ntry again: ");

					}
				}
				break;
			case 4:
				System.out.println("You have less than 3 for these product(s): ");
				ref.PrintWarningMsg();
				break;
			case 5:
				System.out.println("Goodbye!");
				break;
			default:
				System.out.println("Wrong option, try again!");
				break;
			}
		} while (option != 5);

		in.close();
	}

}
