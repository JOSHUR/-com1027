package labs.Week_04;

public class AcademicsList {

	private String name[];
	private int endOfArray;
	
	public AcademicsList() {}
	
	public void addNames(String newName) {
		this.name[endOfArray] = newName;
		endOfArray++;
	}
	
	public String displayNames() {
		for (String name : name) {
			if (name != null) {
				System.out.println("Name is: " + name);
			}
		}

	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}

}
