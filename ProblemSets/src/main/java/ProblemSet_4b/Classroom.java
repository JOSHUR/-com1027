package ProblemSet_4b;

public class Classroom {
	private String room;
	private final int capacity = 20;
	private Student[] maxStudent;
	
	public Classroom(String room) {
		this.room = room;
		this.maxStudent =  new Student[20];
		
	}
	
	public String getRoom() {
		return room;
	}

	public void setRoom(String room) {
		this.room = room;
	}

	public int getCapacity() {
		return capacity;
	}

	public void addStudents(int index, char initial, String surname) {
		if (maxStudent[index] == null) {
			maxStudent[index] = new Student(initial, surname);
		}
		else {
			
		}
		
		
	}
	
	public String getSummary() {
		String output = "";
		if(maxStudent[0] == null) {
			return "No students added";
		}
		else {
			for (int x = 0;x < 20; x++) {
				if (maxStudent[x] != null) {
					output = output + maxStudent[x].getStudentDetails() + "\n";
				}
				
			}
			return output;
		}
	}
	
	public int howManyStudents() {
		int count = 0;
		for (int x = 0; x < 20; x++) {
			if (maxStudent[x] != null) {
				count++;
			}
		}
		return count;
	}

}
