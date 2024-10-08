package ProblemSet_3b;

public class AnnualSalary {
	private double salary;
	private final double PERSONAL_ALLOWANCE = 12570.0;
	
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
		double aDifference, Atax, hDifference, Htax, bDifference, Btax, buffer;
		
		if(salary >125140.0) {
			//calculate tax for 45%
			 aDifference = salary - 125140.0;
		     Atax = aDifference * 0.45;
		     buffer = salary - aDifference;
		     
		     hDifference = buffer - 50271.0;
		     Htax = hDifference * 0.4;
		     buffer = buffer - 50271.0;
		     
		     bDifference = buffer - PERSONAL_ALLOWANCE;
		     Btax = bDifference * 0.2;
		     return Atax + Htax + Btax;
		     
		}
		else if (salary > 50271.0) {
			//calculate tax for 40%
			 hDifference = salary - 50271.0;
		     Htax = hDifference * 0.4;
		     buffer = salary - 50271.0;
		     
		     bDifference = buffer - PERSONAL_ALLOWANCE;
		     Btax = bDifference * 0.2;
		     return Htax + Btax;
		}
		else if (salary > PERSONAL_ALLOWANCE) {
			// calculate tax for 20%
			 bDifference = salary - PERSONAL_ALLOWANCE;
			 Btax = bDifference * 0.2;
			 return Btax;
		}
		else {
			// no tax 
			return 0.0;
		}
		
	}
}
