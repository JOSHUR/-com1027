package ProblemSet_4c;

public class Student {

	private char intial;
	private String surname;
	private Module[] modules;
	
	public Student(char initial, String surname) {
		this.intial = initial;
		this.surname = surname;
	}
	
	public String getStudentDetails() {
		return this.intial + ". " + this.surname + " " + calculateYearAverage() + "%";
	}
	
	public void setModules(int index, String name, double average) {
		if (modules[index] == null) {
			modules[index] = new Module(name, average);
		}
		else {
			modules[index].setCode(name);
			modules[index].setAverage(average);
		}
		
	}
	
	public double calculateYearAverage() {
		double total = 0.0;
		int count = 0;
		for (int x =0;x<8;x++) {
			if (modules[x] != null) {
				total = total + modules[x].getAverage();
				count++;
			}
		}
		return total / count;
	}
	
	public Module getModules(int index) {
		return modules[index];
	}
	
	public String displayArray() {
		String output = "";
		for (int x = 0;x<8;x++) {
			if (modules[x] != null) {
				output = output + modules[x].toString() + "\n";
			}
			
		}
		return output;
	}
	
}
