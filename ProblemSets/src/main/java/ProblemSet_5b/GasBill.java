package ProblemSet_5b;

public class GasBill {
	private String accountNumber;
	private double amount;
	private Customer customer;
	
	public GasBill(String accountNumber, double amount, Customer customer) {
		this.accountNumber = accountNumber;
		this.amount = amount;
		this.customer = customer;
	}
	
	public boolean checkAccountAccuracy() {
		boolean foundMatch = accountNumber.matches("(G)([0-9]{12})");
		return foundMatch;
	}
	
}
