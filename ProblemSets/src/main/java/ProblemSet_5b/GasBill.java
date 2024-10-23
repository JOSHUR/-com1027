package ProblemSet_5b;

import ProblemSet_5c.Customer;

public class GasBill {
	private String accountNumber;
	private double amount;
	private Customer customer;
	
	public GasBill(String accountNumber, double amount, Customer customer) {
		this.accountNumber = accountNumber;
		this.amount = amount;
		this.customer = customer;
	}
	
	public boolean checkAccountAccuracy(String accountNumber) {
		boolean foundMatch = accountNumber.matches("(G)([0-9]{4})(-)([0-9]{4})(-)([0-9]{4})");
		return foundMatch;
	}
	
	public String getCustomer() {
		return customer.toString();
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public String displayAccountDetails() {
		if (checkAccountAccuracy(this.accountNumber)) {
			return "Gas Bill" + "\n" + " Account Number:" + accountNumber + "\n" + " Customer:" + customer.toString() + "\n" + " Amount due:£" + String.format("%.2f",amount);
		}
		else {
			return "Gas Bill" + "\n" + " Account Number:Invalid Account\n" + " Customer:" + customer.toString() + "\n" + " Amount due:£" + String.format("%.2f",amount);
		}
	}

	

	
	
}
