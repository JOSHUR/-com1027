package ProblemSet_2a;

public class Student {
	
	//attributes
	private String firstName;
	private String lastName;
	private int age;	
	
	//constructor
	public Student(String fn, String ln, int pAge) {
		firstName = fn;
		lastName = ln;
		age = pAge;
	}
	
	//getter and setters
	public int getAge() {
		return age;
	}
	
	public void setAge(int newAge) {
		age = newAge;
	}
	
	public String getFullname() {
		return firstName + " " + lastName;
	}
	
	public void setForename(String newName) { 
		firstName = newName;
	}
	
	public void setSurname(String newName) {
		lastName = newName;
	}
			
}
