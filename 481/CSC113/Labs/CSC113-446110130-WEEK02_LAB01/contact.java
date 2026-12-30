//Mohamed Aziz Khelifi - 446110130 - lab1 - CSC113

public class contact {

	private String name, email, address;
	private int mobileNum;
	public static int counter;

	public contact(String n, int mNum, String e, String a) {

		name = n;
		mobileNum = mNum;
		email = e;
		address = a;
		counter++;

	}

	public void setEmail(String e) {

		this.email = e;

	}

	public int getMobileNum() {
		return mobileNum;
	}

	public void display() {

		System.out.println(
				"Name: " + name + " Mobile Number: " + mobileNum + " Email: " + email + " Address: " + address);

	}

}
