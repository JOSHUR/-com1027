package ProblemSet_3c;

public class AnnualSalary {
	private double salary;
	private final double pA = 12570.0;
	private final double basicRate = 50270.0;
	private final double higherRate = 125140.0;
	private double tax;

	// constructor
	public AnnualSalary() {

	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public double getSalary() {
		return this.salary;
		}

	public double calculateTax() {
		if (salary <= pA) {
			return 0.0;
		}
		double taxableSalary = salary - pA;

		if (taxableSalary <= basicRate - pA) {
			tax = taxableSalary * 0.2;
			return tax;
		} else if (taxableSalary <= higherRate - pA) {
			tax = (basicRate - pA) * 0.2;
			tax += (taxableSalary - (basicRate - pA)) * 0.4;
		} else {
			tax = (basicRate - pA) * 0.2;
			tax += (higherRate - basicRate) * 0.4;
			tax += (taxableSalary - (higherRate - pA)) * 0.45;
		}
		return tax;
	}
}
