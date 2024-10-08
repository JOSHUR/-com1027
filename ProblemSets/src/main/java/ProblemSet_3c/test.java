package ProblemSet_3c;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnualSalary salary = new AnnualSalary();
		salary.setSalary(10000);

		Position companyPosition = new Position();
		companyPosition.setRoleName("Cashier");

		Employee employee = new Employee(5678, "Alice", "Ross", salary, companyPosition);

		// Test the string of of the correct format - this is precise.
		System.out.println(employee.toString());
	}

}
