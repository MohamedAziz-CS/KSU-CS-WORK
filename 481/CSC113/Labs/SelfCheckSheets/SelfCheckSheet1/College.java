import java.util.Arrays;

public class College {

	private String name;
	private int numOfDepartment;
	private Department depts[];

	public College(String name, int size) {
		this.name = name;
		depts = new Department[size];
		numOfDepartment = 0;

	}

	public boolean isEmpty() {

		return numOfDepartment <= 0;

	}

	public boolean isFull() {
		
		return numOfDepartment >= depts.length;

	}

	public boolean addDepartment(Department dept) {
		if (numOfDepartment < depts.length) {
			depts[numOfDepartment++] = new Department(dept);
			return true;
		} else
			return false;
	}

	public int searchDepartment(String name) {
		int index = -1;
		for (int i = 0; i < numOfDepartment; i++) {
			if (depts[i] != null && depts[i].getDeptName().equalsIgnoreCase(name))
				index = i;
		}

		return index;
	}

	public boolean removeDepartment(String name) {

		int index = this.searchDepartment(name);

		if (index == -1)
			return false;
		else {
			depts[index] = depts[numOfDepartment - 1];
			depts[numOfDepartment - 1] = null;
			numOfDepartment--;
			return true;
		}

	}

	public int sumofStudent() {
		int num = 0;
		for (int i = 0; i < numOfDepartment; i++) {
			if (depts[i] != null)
				num += depts[i].getNumOfStudents();
		}
		return num;
	}

	public Department[] arrayOfDept(int sNum) {
		int num = 0;

		for (int i = 0; i < numOfDepartment; i++) {
			if (depts[i] != null && depts[i].getNumOfStudents() > sNum)
				num++;
		}
		Department arr[] = new Department[num];

		for (int i = 0, j = 0; i < numOfDepartment; i++) {
			if (depts[i] != null && depts[i].getNumOfStudents() > sNum) {
				arr[j] = new Department(depts[i]);
				j++;
			}
		}
		return arr;
	}

	@Override
	public String toString() {
		return "College [name=" + name + ", numOfDepartment=" + numOfDepartment + ", depts=" + Arrays.toString(depts)
				+ "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNumOfDepartment() {
		return numOfDepartment;
	}

	public void setNumOfDepartment(int numOfDepartment) {
		this.numOfDepartment = numOfDepartment;
	}

	public Department[] getDepts() {
		return depts;
	}

	public void setDepts(Department[] depts) {
		this.depts = depts;
	}

}
