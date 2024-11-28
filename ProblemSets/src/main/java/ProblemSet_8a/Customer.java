package ProblemSet_8a;

public class Customer {
	private String name;
	private String surname;
	public Customer(String fn, String sn) {
		if (validateInfo(fn)) {
			this.name = fn;
		} else {
			throw new IllegalArgumentException("Invalid first name");
		}
		if (validateInfo(sn)) {
			this.surname = sn;
		} else {
			throw new IllegalArgumentException("Invalid surname");
		}
	}
	public char getName() {
		return this.name.charAt(0);
	}
	public String getSurname() {
		return this.surname;
	}
	public boolean validateInfo(String name) {
		boolean form = name.matches("([A-Z][a-z]*)");
		if (form) {
			return true;
		} else {
			return false;
		}
	}
	public void setSurname(String n) {
		this.surname = n;
	}
	public String toString() {
		StringBuilder out = new StringBuilder();
		out.append(getName())
		.append(". ")
		.append(getSurname());
		return out.toString();
	}
}
