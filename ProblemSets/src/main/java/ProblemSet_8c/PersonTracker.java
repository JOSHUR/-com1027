package ProblemSet_8c;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class PersonTracker {
	private ArrayList<Person> personTracker;
	public PersonTracker() {
		this.personTracker = new ArrayList<Person>();
	}
	public String displayList() {
		StringBuilder out = new StringBuilder();
		for (Person person : personTracker) {
			out.append(person.toString() + "\n");
		}
		return out.toString();
	}
	public void readTextFile(String fileName) {
		try (BufferedReader br = new BufferedReader(
			new FileReader(fileName))) {
			String line;
			while ((line = br.readLine()) !=  null) {
				breakLine(line);
			}
		} catch (IOException e) {
			throw new NullPointerException(e.getMessage());
		}
	}
	private void breakLine(String line) {
		String[] split = line.split(" ");
		addPerson(split[0], split[1], Integer.parseInt(split[2]));
	}
	public void addPerson(String fn, String sn, int age) {
		this.personTracker.add(new Person(fn, sn, age));
	}
	public String getPeopleList() {
		return personTracker.toString();
	}
	
}
