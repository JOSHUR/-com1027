package ProblemSet_5a;

public class RainfallYear {
	private int year;
	private double[] rainfallMonths;
	
	public RainfallYear(int year) {
		this.year = year;
		this.rainfallMonths = new double[12];
	}
	
	public double calculateMeanRainfall() {
		double total = 0.0;
		
		for (int x = 0; x < rainfallMonths.length;x++) {
				total += rainfallMonths[x];
		}
		double out = total / rainfallMonths.length;
		return out;
	}
	
	public double calculateHighestRainfall() {
		double highest = 0.0;
		for (int x = 0;x < rainfallMonths.length;x++) {
			if (rainfallMonths[x] > highest) {
				highest = rainfallMonths[x];
			}
		}
		return highest;
	}
	
	public void setRainfallMonths(int index, double data) {
		this.rainfallMonths[index] = data;
	}
	
	public void enterData(double[] array) {
		for (int x = 0;x < rainfallMonths.length;x++) {
			setRainfallMonths(x,array[x]);
		}
	}
	
	public double getRainfallMonth(String month) {
		switch (month.toLowerCase()) {
		case "jan":
			return rainfallMonths[0];	
		case "feb":
			return rainfallMonths[1];
		case "mar":
			return rainfallMonths[2];
		case "apr":
			return rainfallMonths[3];
		case "may":
			return rainfallMonths[4];
		case "jun":
			return rainfallMonths[5];
		case "jul":
			return rainfallMonths[6];
		case "aug":
			return rainfallMonths[7];
		case "sep":
			return rainfallMonths[8];
		case "oct":
			return rainfallMonths[9];
		case "nov":
			return rainfallMonths[10];
		case "dec":
			return rainfallMonths[11];
		case "january":
			return rainfallMonths[0];	
		case "february":
			return rainfallMonths[1];
		case "march":
			return rainfallMonths[2];
		case "april":
			return rainfallMonths[3];
		case "june":
			return rainfallMonths[5];
		case "july":
			return rainfallMonths[6];
		case "august":
			return rainfallMonths[7];
		case "september":
			return rainfallMonths[8];
		case "october":
			return rainfallMonths[9];
		case "november":
			return rainfallMonths[10];
		case "december":
			return rainfallMonths[11];
		default:
			return 0.0;
		}
	}
	
	public int getYear() {
		return this.year;
	}
}
