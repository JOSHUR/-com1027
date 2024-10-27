package ProblemSet_2c;

public class Module {
	private Assessment assessment1;
	private Assessment assessment2;
	private Assessment assessment3;
	private static String name = "COM1027";

	public Module(Assessment ass1, Assessment ass2, Assessment ass3) {
		this.assessment1 = ass1;
		this.assessment2 = ass2;
		this.assessment3 = ass3;
	}

	public double calculateAverage() {
		double total = (assessment1.getMark() * 0.2);
		total = total + (assessment2.getMark() * 0.2);
		total = total + (assessment3.getMark() * 0.6);
		return total;

	}

	@Override
	public String toString() {
		return name + " (" + calculateAverage() + "%)";
	}

}
