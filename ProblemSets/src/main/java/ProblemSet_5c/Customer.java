package ProblemSet_5c;

public class Customer {
	private String name;
	private String surname;

	public Customer(String name, String surname) {
		this.name = name;
		this.surname = surname;
	}

	public char getName() {
		return name.charAt(0);
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	@Override
	public String toString() {
		return getName() + ". " + getSurname();
	}

}
