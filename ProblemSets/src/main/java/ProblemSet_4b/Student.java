package ProblemSet_4b;

public class Student {

	private char intial;
	private String surname;
	
	public Student(char initial, String surname) {
		this.intial = initial;
		this.surname = surname;
	}
	
	public String getStudentDetails() {
		return this.intial + ". " + this.surname;
	}
}
