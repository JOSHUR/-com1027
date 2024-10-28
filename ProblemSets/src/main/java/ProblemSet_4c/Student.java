package ProblemSet_4c;

public class Student {

	private char intial;
	private String surname;
	private Module[] modules;

	public Student(char initial, String surname) {
		this.intial = initial;
		this.surname = surname;
		this.modules = new Module[10];
	}

	public String getStudentDetails() {
		return this.intial + ". "
	    + this.surname + " " 
		+ calculateYearAverage()
		+ "%";
	}

	public void setModules(int index, String name, double average) {
		if (modules[index] == null) {
			modules[index] = new Module(name, average);
		} else {
			modules[index].setCode(name);
			modules[index].setAverage(average);
		}

	}

	public int calculateYearAverage() {
		double total = 0.0;
		double count = 0.0;
		for (int x = 0; x < 8; x++) {
			if (this.modules[x] != null) {
				total = total + this.modules[x].getAverage();
				count++;
			}
		}
		int aver = 0;
		aver = (int) (total / count);
		return aver;
	}

	public Module getModules(int index) {
		return modules[index];
	}

	public String displayArray() {
		String output = "";
		for (int x = 0; x < 8; x++) {
			if (modules[x] != null) {
				output = output 
				+ modules[x].toString() + "\n";
			}

		}
		output = output 
		+ "Year Average: " 
		+ calculateYearAverage() + "%";
		return output;
	}

}
