package ProblemSet_3c;

public class Employee {

	private int id;
	private String forename;
	private String surname;
	private AnnualSalary annualSalary;
	private Position companyPosition;

	public Employee(int id, String forename, String surname,
			AnnualSalary annualSalary, Position companyPosition) {
		this.id = id;
		this.forename = forename;
		this.surname = surname;
		this.annualSalary = annualSalary;
		this.companyPosition = companyPosition;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getForename() {
		return forename;
	}

	public void setForename(String forename) {
		this.forename = forename;
	}

	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public double getSalary() {
		return annualSalary.getSalary();
	}

	public String getPositionName() {
		return companyPosition.getRoleName();
	}

	public void displayEmployeeName() {
		System.out.println(this.forename + " " + this.surname);
	}

	private boolean eligibleForBonus() {
		if (this.annualSalary.getSalary() > 40000.0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public String toString() {
		if (eligibleForBonus()) {
			return getSurname() + ", " + getForename() + " (" + getId() + "): "
					+ getPositionName() + " at £" + getSalary() + " (£"
					+ annualSalary.calculateTax()
					+ " tax) and is eligible for bonus.";

		} else {
			return getSurname() + ", " + getForename() + " (" + getId() + "): "
					+ getPositionName() + " at £" + getSalary() + " (£"
					+ annualSalary.calculateTax()
					+ " tax) and is not eligible for bonus.";

		}
	}
}
