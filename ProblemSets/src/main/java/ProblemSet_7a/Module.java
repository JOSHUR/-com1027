package ProblemSet_7a;

public class Module {
	private String name = null;
	
	public Module(String name) {
		boolean correctForm = name
		.matches("(COM)([0-9]{4})");
		if(correctForm) {
			this.name = name;
		} else {
			this.name = "Error";
		}
	}
	
	public String getName() {
		return this.name;
	}
}
