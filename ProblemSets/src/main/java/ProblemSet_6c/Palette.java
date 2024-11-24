package ProblemSet_6c;


public class Palette {
	private P_COLOUR[] primaryColours;
	private int count = 0;
	public Palette() {
		this.primaryColours = new P_COLOUR[2];
		count = 0;
	}
	public Palette(P_COLOUR[] colour) {
		this.primaryColours = new P_COLOUR[2];
		this.primaryColours = colour;
		count = colour.length - 1;
	}
	public void addColour(P_COLOUR colour) {
		if (count < 3 && !containsColour(colour)) {
			primaryColours[count] = colour;
			count++;
		}
	}
	public String getColours() {
		if (count == 0) {
			return "No colours added";
		}
		StringBuilder colourNames = new StringBuilder();
		for (int i = 0; i < count; i++) {
			colourNames.append(primaryColours[i]);
			if (i < count - 1) {
				colourNames.append(", ");
			}
		}
		return colourNames.toString();
	}
	private boolean containsColour(P_COLOUR colour) {
		for (int x = 0; x < count; x++) {
			if (primaryColours[x] == colour) {
				return true;
			}
		}
		return false;
	}
	public String mixColours() {
		if (count == 3) {
			return "Black";
		} else if (count == 1) {
			return primaryColours[0].toString();
		} else {
			if (primaryColours[0].toString() == "RED" && primaryColours[1].toString() == "YELLOW") {
				return "ORANGE";
			} else if (primaryColours[0].toString() == "BLUE" && primaryColours[1].toString() == "YELLOW") {
				return "GREEN";
			} else if (primaryColours[0].toString() == "BLUE" && primaryColours[1].toString() == "RED") {
				return "PURPLE";
			} else {
				return "";
			}
		}
	}
	public String display() {
		StringBuilder output = new StringBuilder();
		output.append(primaryColours[0].toString());
		output.append(", ");
		output.append(primaryColours[1].toString());
		output.append(" = ");
		output.append(mixColours());
		return output.toString();
	}
}
