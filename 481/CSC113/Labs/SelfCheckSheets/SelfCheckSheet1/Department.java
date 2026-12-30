import java.util.Arrays;

public class Department {
	private String deptName;
	private int numOfStudents, numOfInstructors;
	private Instructor inst[];

	public Department(String name, int numS, int size) {
		this.deptName = name;
		this.numOfStudents = numS;
		inst = new Instructor[size];
		numOfInstructors = 0;
	}

	public Department(Department dept) {
		deptName = dept.deptName;
		numOfStudents = dept.numOfStudents;
		inst = new Instructor[dept.inst.length];
		numOfInstructors = dept.numOfInstructors;
		for (int i = 0; i < dept.numOfInstructors; i++) {
			inst[i] = dept.inst[i];
		}
	}

	public boolean addInstructor(Instructor ins) {
		if (numOfInstructors < inst.length) {
			inst[numOfInstructors++] = ins;
			return true;
		} else
			return false;

	}

	@Override
	public String toString() {
		return "Department [deptName=" + deptName + ", numOfStudents=" + numOfStudents + ", numOfInstructors="
				+ numOfInstructors + ", inst=" + Arrays.toString(inst) + "]";
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public int getNumOfStudents() {
		return numOfStudents;
	}

	public void setNumOfStudents(int numOfStudents) {
		this.numOfStudents = numOfStudents;
	}

	public int getNumOfInstructors() {
		return numOfInstructors;
	}

	public void setNumOfInstructors(int numOfInstructors) {
		this.numOfInstructors = numOfInstructors;
	}

	public Instructor[] getInst() {
		return inst;
	}

	public void setInst(Instructor[] inst) {
		this.inst = inst;
	}

}
