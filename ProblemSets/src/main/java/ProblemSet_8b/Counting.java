package ProblemSet_8b;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Counting {
	public Counting() { }
	public String readTextFile(String fileName) {
		int count = 0;
		StringBuilder output = new StringBuilder("");
		try (BufferedReader br = new BufferedReader(
			new FileReader(fileName))) {
			String line;
			while ((line = br.readLine()) !=  null) {
				count++;
				output.append(line)
				.append(" : " + count)
				.append("\n");
			}
		} catch (IOException e) {
			throw new NullPointerException(e.getMessage());
		}
		return output.toString();
	}
}
