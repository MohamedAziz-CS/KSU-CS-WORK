//Mohamed Aziz Khelifi - 446110130 - lab10 - CSC113

import java.io.*;

public class file {

	public static void main(String[] args) {
		try {
			File f = new File("equations.dat");
			FileInputStream input = new FileInputStream(f);
			DataInputStream in = new DataInputStream(input);

			File F2 = new File("Results.txt");
			FileOutputStream Fout2 = new FileOutputStream(F2);
			PrintWriter PW = new PrintWriter(Fout2);

			double op1, op2;
			char oper;
			boolean finish = false;

			while (!finish) {
				try {
					op1 = in.readDouble();
					oper = in.readChar();
					op2 = in.readDouble();

					switch (oper) {
					case '+':
						PW.println(op1 + op2);
						break;
					case '-':
						PW.println(op1 - op2);
						break;
					case '*':
						PW.println(op1 * op2);
						break;
					case '/':
						PW.println(op1 / op2);
						break;
					}
				} catch (EOFException e) {
					finish = true;
					in.close();
					PW.close();
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
