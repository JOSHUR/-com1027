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
		double totalVAT = 0.0;

	    for (Charge charge : charges) {
	        if (charge.getService().getRate() == rate) {
	            switch (rate) {
	                case STANDARD:
	                    totalVAT += charge.getCharge() * 0.2;
	                    break;
	                case LOW:
	                    totalVAT += charge.getCharge() * 0.05;
	                    break;
	                case ZERO:
	                    totalVAT += 0.0;
	                    break;
	                default:
	                	totalVAT += 0.0;
	                	break;
	            }
	        }
	    }

	    // Round to two decimal places
	    return Math.round(totalVAT * 100.0) / 100.0;
	}
	@Override
	public double calculateTotalChargeIncVat() {
		// TODO Auto-generated method stub
		double total = 0.0;
		for (Charge charge: charges) {
			if (charge.getService().getRate() == VATRate.STANDARD) {
				total += (charge.getCharge() * 0.2);
			} else if (charge.getService()
				.getRate() == VATRate.LOW) {
				total += (charge.getCharge() * 0.05);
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
