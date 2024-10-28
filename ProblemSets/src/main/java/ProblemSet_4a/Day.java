package ProblemSet_4a;



public class Day {

	private String name;
	private Session[] sessions;

	public Day(String name) {
		this.name = name;
		this.sessions = new Session[15];
	}

	public void setSession(int index, String name,
	int startTime, int endTime) {
		if (this.sessions[index] == null) {
			this.sessions[index] = new Session(name,
			startTime, endTime);
		}

		this.sessions[index].setSessionName(name);
		this.sessions[index].setStartTime(startTime);
		this.sessions[index].setEndTime(endTime);
	}

	@Override
	public String toString() {
		// return tostring on labsheet
		String output = "";
		for (int x = 0;
		x < 3; x++) {
			if (sessions[x] != null) {
				output = output + this.sessions[x]
				.getSessionName() + ": "
						+ this.sessions[x].
						getStartTime() + " - "
						+ this.sessions[x].
						getEndTime() + "\n";
			}

		}
		return output;

	}

	public String getName() {
		return this.name;
	}

	public Session getSessions(int index) {
		return this.sessions[index];
	}

}
