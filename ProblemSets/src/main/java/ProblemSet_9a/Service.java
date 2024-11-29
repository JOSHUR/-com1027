package ProblemSet_9a;

public class Service {
	private String code;
	private String name;
	private VATRate rate;
	public Service(String c, String n, VATRate r) {
		boolean form = c.matches("([A-Z]{4}[0-9]{5})");
		if (n == null) {
			throw new NullPointerException("null input");
		} else {
			this.name = n;
		}
		if (!form) {
			throw new IllegalArgumentException("incorrect form");
		} else {
			this.code = c;
		}
		
		this.rate = r;
	}
	public String getCode() {
		return code;
	}
	public String getName() {
		return name;
	}
	public VATRate getRate() {
		return this.rate;
	}
}
