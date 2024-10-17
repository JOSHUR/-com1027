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
		 // return tostring on labsheet
		return this.sessions[0].getSessionName() + ": " + this.sessions[0].getStartTime() + " - " + this.sessions[0].getEndTime() + "\n";
	}
	
	public String getName() {
		return this.name;
	}
	
	public Session getSessions(int index) {
		return this.sessions[index];
	}
	
	
}
