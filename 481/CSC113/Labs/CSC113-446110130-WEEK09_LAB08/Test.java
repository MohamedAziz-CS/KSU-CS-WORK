import java.util.*;

public class Test {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		Student s1 = new Student("Aziz", 229, 19, 446, 4);
		System.out.println("Enter number of points and hours: ");
		String points = in.next();
		int h = in.nextInt();
		System.out.println("Display GPA: " + s1.calculateGPA(points, h));
		in.close();
	}

}
