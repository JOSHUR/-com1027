package ProblemSet_3c;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnualSalary salary = new AnnualSalary();
		salary.setSalary(126500);

		Position companyPosition = new Position();
		companyPosition.setRoleName("Senior Lecturer");

		Employee employee = new Employee(1234, "Stella", "Kazamia", salary, companyPosition);
		// Test the string of of the correct format - this is precise.
		System.out.println(employee.toString());
	}

}
