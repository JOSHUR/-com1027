package ProblemSet_5c;

public class Pizza {
	private String[] topping;
	
	public Pizza() {
		this.topping = new String[9];
	}
	public void addToppings(String[] toppings) {
		for (int x =0;x<toppings.length;x++) {
			this.topping[x] = toppings[x];
		}
		}
	
	public String printToppings() {
		String output = "";
		for (int x = 0;x < topping.length;x++) {
			if (topping[x] != null) {
				if (topping[x+1] == null) {
					output = output + topping[x];
				}
				else {
				output = output + topping[x] + ",";
				}
			}
		}
		return output;
	}
	
	public double calculateCost() {
			if (topping[0] == null) {
				return 0.0;
			}
			else if (topping[0] != null && topping[1] == null) {
				return 9.99;
			}
			else if(topping[3] == null && topping[2] != null) {
				return 10.99;
			}
			else if (topping[4] != null && topping[5] == null) {
				return 11.99;
			}
			else if (topping[5] != null && topping[6] == null) {
				return 12.99;
			}
			else if (topping[6] != null && topping[7] == null) {
				return 13.99;
			}
			else if (topping[7] != null && topping[8] == null) {
				return 14.99;
			}
			else if (topping[8] != null && topping[9] == null) {
				return 15.99;
			}
			else {
				return 14.99;
			}
			
		
	}
}
