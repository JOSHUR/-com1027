package ProblemSet_9c;

import java.util.ArrayList;

public class Hotel {
	private String name;
	private ArrayList<IGuest> guests;
	public Hotel(String name) {
		this.name = name;
		this.guests = new ArrayList<IGuest>();
	}
	public void addGuest(IGuest guest) {
		guests.add(guest);
	}
	public String printGuestList() {
		StringBuilder out = new StringBuilder();
		out.append(this.name + " Hotel")
		.append("\n")
		.append("Guest List")
		.append("\n");
		for (IGuest guest: guests) {
			out.append(guest.toString() + "\n");
		}
		return out.toString();
	}
	public String getName() {
		return this.name;
	}
	public ArrayList<IGuest> getGuests() {
		return guests;
	}
}
