package ProblemSet_9c;

public interface IGuest {
	public void addCharge(Service service, double charge);
	public double calculateTotalChargeWithoutVAT();
	public double calculateVATChargeAtRate(VATRate rate);
	public double calculateTotalChargeIncVat();
	public String toString();
}
