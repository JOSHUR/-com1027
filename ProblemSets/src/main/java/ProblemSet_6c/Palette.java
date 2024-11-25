package ProblemSet_6c;


public class Palette {
	private P_COLOUR[] primaryColours;
	private int count = 0;
	public Palette() {
		this.primaryColours = new P_COLOUR[3];
		count = 0;
	}
	public Palette(P_COLOUR[] colour) {
		if (colour.length > 3) {
			throw new IllegalArgumentException("void");
		}
		this.primaryColours = new P_COLOUR[3];
		this.primaryColours = colour;
		count = colour.length - 1;
	}
	public void addColour(P_COLOUR colour) {
		if (colour == null) {
			throw new
			IllegalArgumentException("Colour cannot be null");
		}
		if (count >= 3) {
			throw new
			IllegalArgumentException("Cannot add more than 3 colours");
		}
		if (containsColour(colour)) {
			throw new
			IllegalArgumentException("Colour already in palette");
		}
		primaryColours[count] = colour;
		count++;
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
			for (int x = 0; x < 3; x++) {
				if (primaryColours[x] != null) {
					return primaryColours[x].name();
				} 
			} return "";
		} else if (count == 0) {
			return "";
		} else {
			if (primaryColours[0].name() == "RED"
			&& primaryColours[1].name() == "YELLOW") {
				return "ORANGE";
			} else if (primaryColours[0].name() == "BLUE"
			&& primaryColours[1].name() == "YELLOW") {
				return "GREEN";
			} else if (primaryColours[0].name() == "BLUE"
			&& primaryColours[1].name() == "RED") {
				return "PURPLE";
			} else {
				return "";
			}
		}
	}
	public String display() {
		StringBuilder output = new StringBuilder();
		output.append(primaryColours[0].name());
		output.append(", ");
		output.append(primaryColours[1].name());
		output.append(" = ");
		output.append(mixColours());
		return output.toString();
	}
}
