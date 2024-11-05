package ProblemSet_6a;

public class Supplier {
	private String name;
	private String phone;
	
	public String getName() {
		return name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		boolean form1 = phone
		.matches("(01483-)([0-9]{6})");
		boolean form2 = phone
		.matches("(01483)([0-9]{6})");
		if (form1 || form2) {
			this.phone = phone;
		} else {
			throw new IllegalArgumentException("Invalid phone format");
		}
	}
	
	public Supplier(String name, String phone) {
		this.name = name;
		setPhone(phone);
	}
	
	public String toString() {
		return name + "(" + phone + ")";
	}
	
	
}
