package ProblemSet_2b;

public class Food {

	
	private String name;
	private double sugar;
	
	public Food(String name, double sugar) {
		this.name = name;
		this.sugar = sugar;
		}
	
	public String getName() {
		return name;
	}
	
	public double getAmountOfSugar() {
		return sugar;
	}
}
