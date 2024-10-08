package ProblemSet_3b;

public class AnnualSalary {
	private double salary;
	private final double PERSONAL_ALLOWANCE = 12570.0;
	private final double basicRate = 50270.0;
	private final double higherRate = 125140.0;
	private double tax;
	
	//constructor 
	public AnnualSalary() {
		
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public double getSalary() {
		return this.salary;
	}
	
	public double calculateTax() {
		if (salary <= PERSONAL_ALLOWANCE) {
			return 0.0;
		}
		double taxableSalary = salary - PERSONAL_ALLOWANCE;
		
		if (taxableSalary <= basicRate - PERSONAL_ALLOWANCE) {
		    tax = taxableSalary * 0.2;
			return tax;
		}
		else if(taxableSalary <= higherRate - PERSONAL_ALLOWANCE) {
			tax = (basicRate - PERSONAL_ALLOWANCE) * 0.2;
			tax += (taxableSalary - (basicRate - PERSONAL_ALLOWANCE)) * 0.4;
		}
		else {
			tax = (basicRate - PERSONAL_ALLOWANCE) * 0.2;
			tax += (taxableSalary - (basicRate- PERSONAL_ALLOWANCE)) * 0.4;
			tax += (taxableSalary - (higherRate - PERSONAL_ALLOWANCE)) * 0.45;
			tax = tax - 0.4;
		}
		return tax;
	}
}
