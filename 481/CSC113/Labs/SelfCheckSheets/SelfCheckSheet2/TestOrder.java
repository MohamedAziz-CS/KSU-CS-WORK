import java.util.Scanner;

public class TestOrder {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Enter customer name: ");
		String nameC = in.next();
		System.out.println("Enter maximum number of Pastries: ");
		int size = in.nextInt();
		Order o1 = new Order(nameC, size);

		int option = 0;
		do {
			System.out.println("1- Add a new Pastry");
			System.out.println("2- Print all pastries ");
			System.out.println("3- Print total cost of the order");
			System.out.println("4- Print the number of the party cake(s)");
			System.out.println("5- Print all cupcake with specific Flavor");
			System.out.println("6- Exit");
			System.out.print("Enter your option: ");
			option = in.nextInt();

			switch (option) {
			case 1:
				System.out
						.println("What do you want, 1- CupCake 2- PartyCake? (Enter the number for what you chose): ");
				int op = in.nextInt();
				switch (op) {
				case 1:
					System.out.println("What Type of cupcakes? ");
					String cname = in.next();
					System.out.println("What flavor? ");
					String fname = in.next();
					System.out.println("What size? (S or M or L) ");
					char sname = in.next().charAt(0);
					System.out.println("Enter the id: ");
					int id = in.nextInt();

					System.out.println("With Fruit? (Yes or no)");
					String chose = in.next();
					boolean f = false;
					if (chose.equalsIgnoreCase("yes"))
						f = true;
					else
						f = false;
					if (o1.addPastry(new CupCake(cname, fname, sname, id, f)))
						System.out.println("Pastry added successfully");
					else
						System.out.println("Pastry didnt add successfully");
					break;

				case 2:
					System.out.println("What Type of Party Cake? ");
					cname = in.next();
					System.out.println("What flavor? ");
					fname = in.next();
					System.out.println("What size? (S or M or L) ");
					sname = in.next().charAt(0);
					System.out.println("Enter the id: ");
					id = in.nextInt();

					System.out.println("Number of Tiers? ");
					int t = in.nextInt();
					if (t < 1) {
						System.out.println("Invalid Number of Tiers");
						break;
					}

					if (o1.addPastry(new PartyCake(cname, fname, sname, id, t)))
						System.out.println("Pastry added successfully");
					else
						System.out.println("Pastry didnt add successfully");

					break;
				default:
					System.out.println("Wrong option, try again!");
					break;
				}
				break;

			case 2:
				o1.displayAll();
				break;

			case 3:
				System.out.println("Total cost is " + o1.getTotalCost());
				break;
			case 4:
				System.out.println("Number of Party Cakes is " + o1.countPastry("PartyCake"));
				break;
			case 5:
				System.out.println("What flavor?");
				String ff = in.next();
				Pastry[] arr = o1.getCupCake(ff);
				if (arr == null || arr.length == 0) {
					System.out.println("Nothing found");
				} else {
					for (int i = 0; i < arr.length; i++) {
						System.out.println(arr[i].toString());
					}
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
	}

}
