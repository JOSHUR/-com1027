package ProblemSet_6b;

import java.util.ArrayList;

public class Palette {
	private P_COLOUR[] primaryColours;
	private int count = 0;
	
	public Palette() {
		this.primaryColours = new P_COLOUR[2];
		count = 0;
	}
	public Palette(P_COLOUR colour[]) {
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
		if(count == 0) {
			return "No colours added";
		}
		
		StringBuilder colourNames = new StringBuilder();
		for (int i = 0; i < count;i++) {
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
}
