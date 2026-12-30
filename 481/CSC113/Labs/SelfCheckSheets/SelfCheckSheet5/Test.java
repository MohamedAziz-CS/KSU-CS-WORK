import java.util.*;

public class Test {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		ItemList l = new ItemList();

		Item i1 = new Item(1, "UHD TV", 5000);
		Item i2 = new Item(2, "Hard disk", 200);
		Item i3 = new Item(3, "Digital Camera", 1200);
		Item i4 = new Item(4, "PS 4", 500);

		l.insertAtFront(i4);
		l.insertAtFront(i2);
		l.insertAtFront(i1);
		if (l.insertAfter(i3, 2)) {
			System.out.println("Item added!");
		}
		System.out.println("Number of Items: " + l.count());
		System.out.println("Removed: " + l.removeFromBack());
		Item n[] = l.convertToArray();
		for (int i = 0; i < n.length; i++) {
			System.out.println(n[i]);
		}

		System.out.println("Enter Id: ");
		int x = in.nextInt();
		System.out.println(l.searchItem(x));
		l.printAll();
		in.close();

	}

}
