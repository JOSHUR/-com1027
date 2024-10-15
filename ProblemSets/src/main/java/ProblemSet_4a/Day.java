package ProblemSet_4a;

import java.util.Arrays;

public class Day {

	private String name;
	private Session sessions[];
	
	public Day(String name) {
		this.name = name;
		this.sessions = new Session[4];
	}

	public void setSession(int index, String name, int startTime, int endTime) {
		this.sessions[index].setSessionName(name);
		this.sessions[index].setStartTime(startTime);
		this.sessions[index].setEndTime(endTime);
	}
	@Override
	public String toString() {
		return "Day [name=" + name + ", sessions=" + Arrays.toString(sessions) + "]";
	}
	
	
}
