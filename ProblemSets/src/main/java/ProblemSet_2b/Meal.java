package ProblemSet_2b;

public class Meal {

	private Food mealOne;
	private Food mealTwo;
	
	public Meal(Food mealOne, Food mealTwo) {
		this.mealOne = mealOne;
		this.mealTwo = mealTwo;
	}
	
	public double calculateTotalSugarLevel() {
		return mealOne.getAmountOfSugar() + mealTwo.getAmountOfSugar();
	}
}
