package ProblemSet_9a;

public class Service {
	private String code;
	private String name;
	private VATRate rate;
	public Service(String c, String n, VATRate r) {
		if (c == null) {
			throw new NullPointerException("null input");
		} else {
			this.code = c;
		}
		if (n == null) {
			throw new NullPointerException("null input");
		} else {
			this.name = n;
		}
		if (r == null) {
			throw new NullPointerException("null input");
		} else {
			this.rate = r;
		}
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
