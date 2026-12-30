//Mohamed Aziz Khelifi - 446110130 - lab7 - CSC113
public class Main {
	public static void main(String[] args) {

		int[] array = { 1, 2, 3, 4, 5 };
		
		for (int i = 0; i < array.length; i++)
			System.out.print(array[i] + " ");
		System.out.println();
		
		
		Reverse(array, array.length);
	}

	public static void Reverse(int[] list, int n) {
		if (n == 0)
			return;
		System.out.print(list[n - 1] + " ");
		Reverse(list, n - 1);

	}
}
