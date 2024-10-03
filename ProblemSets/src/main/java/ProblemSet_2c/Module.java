package ProblemSet_2c;

public class Module {
	private Assessment assessment1;
	private Assessment assessment2;
	private Assessment assessment3;
	
	public Module(Assessment assessment1, Assessment assessment2, Assessment assessment3) {
		this.assessment1 = assessment1;
		this.assessment2 = assessment2;
		this.assessment3 = assessment3;
	}
	
	public double calculateAverage() {
		double total = this.assessment1.getMark() + this.assessment2.getMark() + this.assessment3.getMark();
		return total / 3;
	}
	
	
}
