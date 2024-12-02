package ProblemSet_9b;

import java.util.ArrayList;

public class Guest implements IGuest {
	private String forename;
	private String surname;
	private String address;
	private String telephone;
	private ArrayList<Charge> charges;
	public Guest(String fn, String sn, String a, String t) {
		this.forename = fn;
		this.surname = sn;
		this.address = a;
		this.telephone = t;
		this.charges = new ArrayList<Charge>();
	}
	public String getForename() {
		return forename;
	}
	public String getSurname() {
		return surname;
	}
	public String getAddress() {
		return address;
	}
	public String getTelephone() {
		return telephone;
	}
	public ArrayList<Charge> getCharges() {
		return charges;
	}
	@Override
	public void addCharge(Service service, double charge) {
		// TODO Auto-generated method stub
		charges.add(new Charge(service, charge));
	}
	@Override
	public double calculateTotalChargeWithoutVAT() {
		// TODO Auto-generated method stub
		double sum = 0.0;
		for (Charge charge : charges) {
			sum += charge.getCharge();
		}
		return sum;
	}
	@Override
	public double calculateVATChargeAtRate(VATRate rate) {
		// TODO Auto-generated method stub
		double amount = calculateTotalChargeWithoutVAT();
		double out = 0.0;
		if (rate == VATRate.ZERO) {
			out = 0.0;
		} else if (rate == VATRate.STANDARD) {
			out = (amount * 0.2);
		} else if (rate == VATRate.LOW) {
			out = (amount * 0.05);
		}
		return out;
	}
	@Override
	public double calculateTotalChargeIncVat() {
		// TODO Auto-generated method stub
		double total = 0.0;
		for (Charge charge: charges) {
			if (charge.getService().getRate() == VATRate.STANDARD) {
				total += (charge.getCharge() * 0.2) / 100;
			} else if (charge.getService()
				.getRate() == VATRate.LOW) {
				total += (charge.getCharge() * 0.05) / 100;
			}
		}
		return total + calculateTotalChargeWithoutVAT();
	}
	public String toString() {
		StringBuilder out = new StringBuilder();
		out.append(forename + " " + surname)
		.append(", ")
		.append(address)
		.append(", ")
		.append(telephone);
		return out.toString();
	}
}
