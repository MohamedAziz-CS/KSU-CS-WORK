//Mohamed Aziz Khelifi - 446110130 - lab9 - CSC113

import java.util.InputMismatchException;
import java.util.*;

public class Student extends Person {
	private int SID, level;

	public Student(String n, int nid, int a, int sid, int l) throws NegativeNumberException {
		super(n, nid, a);
		SID = sid;
		this.level = l;
	}

	public double calculateGPA(String points, int hours) {
		Boolean ok = true;
		int npoints = 0;
		while (ok == true) {
			try {
				Scanner sc = new Scanner(points);
				npoints = sc.nextInt();
				ok = false;
				sc.close();
			} catch (InputMismatchException ex) {
				System.out.println("points should be an integer. Enter new points:");
				Scanner in = new Scanner(System.in);
				points = in.next();
				in.close();
			}
		}

		return (double) npoints / hours;

	}

	@Override
	public String toString() {

		return super.toString() + " Student [SID=" + SID + ", level=" + level + "]";
	}

	public int getSID() {
		return SID;
	}

	public void setSID(int sID) {
		SID = sID;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

}
