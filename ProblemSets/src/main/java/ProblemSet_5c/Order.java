package ProblemSet_5c;

import java.util.ArrayList;
import java.util.List;

public class Order {
	private List<Pizza> pizzas;
	private Customer customer;
	
	public Order(Customer customer) {
		this.customer = customer;
		this.pizzas = new ArrayList<>();
	}
	
	public void addPizza(Pizza pizza) {
		this.pizzas.add(pizza);
	}
	
	public double calculateTotal() {
		double total = 0.0;
		for (int x =0; x < pizzas.size(); x++) {
			total += ((Pizza) pizzas).calculateCost();
		}
		return total;
	}
	
	public String printReceipt() {
	   String output = "";
	   output = output + "Customer: " + this.customer.toString() + "\n";
	   output = output + "Number of pizzas: " + this.pizzas.size() + "\n";
	   output = output + "Total cost: " + calculateTotal() + "\n";
	   return output;
	}
}
