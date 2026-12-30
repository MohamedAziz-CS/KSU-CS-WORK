
public class Recursion {

	public static void main(String[] args) {
		countdown(5);
		System.out.println();
		System.out.println(sum(5));
		System.out.println(factorial(5));
		System.out.println(power(2, 4));
		System.out.println(countDigits(333444555));
		System.out.println(sumDigits(472));
		System.out.println(multiply(4, 3));
		System.out.println(countDigit(0, 0));
		printBinary(13);
	}

	public static void countdown(int n) {
		if (n <= 0)
			return;
		else {
			System.out.print(n + " ");
			countdown(n - 1);

		}
	}

	public static int sum(int n) {
		if (n == 0) {
			return 0;
		} else {
			return n + sum(n - 1);

		}

	}

	public static long factorial(int n) {
		if (n == 0)
			return 1;
		else {
			return n * factorial(n - 1);
		}
	}

	public static long power(int base, int exponent) {
		if (exponent == 0)
			return 1;
		else {
			return base * power(base, exponent - 1);
		}
	}

	public static int countDigits(int n) {
		if (n <= 9)
			return 1;
		else {
			return 1 + countDigits(n / 10);
		}
	}

	public static int sumDigits(int n) {
		if (n < 10)
			return n;
		else {
			return n % 10 + sumDigits(n / 10);
		}
	}

	public static int multiply(int a, int b) {
		if (b == 0)
			return 0;
		else {
			return a + multiply(a, b - 1);
		}
	}

	public static int countDigit(int n, int digit) {
		if (n < 10)
			return n == digit ? 1 : 0;
		else {
			return (n % 10 == digit ? 1 : 0) + countDigit(n / 10, digit);
		}
	}

	public static void printBinary(int n) {
		if (n < 2)
			System.out.print(n);

		else {
			printBinary(n / 2);
			System.out.print(n % 2);
		}
	}

}
