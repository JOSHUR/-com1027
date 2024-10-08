package labs.Week_03;

public class User {
	private String name;
	private Email email;
	
	public User(String fullName, Email emailAddress) {
		this.name = fullName;
		this.email = emailAddress;
		
	}

	@Override
	public String toString() {
		return "User [name=" + name + ", email=" + email + "]";
	}
	
	
}
