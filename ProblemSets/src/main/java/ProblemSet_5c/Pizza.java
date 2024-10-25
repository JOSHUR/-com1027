package ProblemSet_5c;

public class Pizza {
	private String[] topping;
	
	public Pizza() {
		this.topping = new String[10];
	}
	public void addToppings(String[] toppings) {
		for (int x =0;x<toppings.length;x++) {
			if(toppings[x] == null) {
				topping[x] = null;
			}
			else {
			this.topping[x] = toppings[x];
			}
		}
		}
	
	public String printToppings() {
		String output = "";
		for (int x = 0;x < topping.length;x++) {
			if (topping[x] != null) {
				if(topping[x+1] == null && (x > 6)| (x < 4)) {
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
			int toppingCount = 0;
			for (int x= 0; x < topping.length; x++) {
				if(topping[x] != null) {
					toppingCount++;
				}
			}
			
			switch(toppingCount) {
			case 0: return 0.0;
			case 1: return 9.99;
			case 2: return 10.99;
			case 3: return 10.99;
			case 4: return 11.99;
			case 5: return 11.99;
			case 6: return 12.99;
			case 7: return 13.99;
			case 8: return 14.99;
			case 9: return 15.99;
			default: return 14.99;
			}
			
			
		
	}
}
