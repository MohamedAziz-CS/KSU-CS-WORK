//Mohamed Aziz Khelifi - 446110130 - lab11 - CSC113

import java.io.*;

public class file2 {

	public static void main(String[] args) {
		Chocolate ch1 = new Chocolate("Dark", 60);
		Chocolate ch2 = new Chocolate("white", 30);
		Chocolate ch3 = new Chocolate("Milk", 28);

		try {

			File f = new File("Chocolates.dat");
			FileOutputStream fos = new FileOutputStream(f);
			ObjectOutputStream oos = new ObjectOutputStream(fos);

			oos.writeObject(ch1);
			oos.writeObject(ch2);
			oos.writeObject(ch3);

			oos.close();

		} catch (FileNotFoundException e) {

			System.out.println("File is not found.");
		}

		catch (IOException e) {
			e.printStackTrace();
		}

		ObjectInputStream ois = null;
		PrintWriter PW = null;

		try {

			File f2 = new File("Chocolates.dat");
			FileInputStream fis = new FileInputStream(f2);
			ois = new ObjectInputStream(fis);

			File f3 = new File("Report.txt");
			FileOutputStream fos1 = new FileOutputStream(f3);
			PW = new PrintWriter(fos1);

			while (true) {
				Object c = ois.readObject();
				if (c instanceof Chocolate) {
					if (((Chocolate) c).getQuantity() < 40)
						PW.println(((Chocolate) c).getType());
				}
			}

		} catch (EOFException e) {

			System.out.println("We have read all the file!");

		}

		catch (FileNotFoundException e) {

			System.out.println("File is not found.");
		} catch (ClassNotFoundException e) {
			System.out.println("Class is not found");
		}

		catch (IOException e) {
			e.printStackTrace();
		}

		finally {
			if (PW != null)
				PW.close();
			try {
				if (ois != null)
					ois.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

}