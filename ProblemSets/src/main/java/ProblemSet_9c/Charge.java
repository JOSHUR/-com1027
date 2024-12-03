package ProblemSet_9c;

public class Charge {
	private Service service;
	private double charge;
	public Charge(Service service, double charge) {
		if (service == null) {
			throw new IllegalArgumentException("null input");
		} else {
			this.service = service;
		}
		if (charge <= 0.0) {
			throw new IllegalArgumentException("null input");
		} else {
			this.charge = charge;
		}
	}
	public Service getService() {
		return this.service;
	}
	public double getCharge() {
		return this.charge;
	}
	/**
	 * this method calculate the VAT rate for a service.
	 * @return rate as a double
	 */
	public double calculateVAT() {
		double rate = 0.0;
		switch (this.service.getRate()) {
		case ZERO: rate = 0.0; break;
		case LOW: rate = 5.0; break;
		case STANDARD: rate = 20.0; break;
		default: rate = 0.0;
		}
		return rate;
	}
}
