package labs.Week_04;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Create an array of strings. Arrays always have a fixed size.
		String[] names = new String[20];

		// Assign values to the first two elements of the array.
		names[0] = "Helen";
		names[1] = "Stella"; // Toggle breakpoint here.

		// Loop through the array and print out all of its values.
		for (String name : names) {
			if (name != null) {
				System.out.println("Name is: " + name);
			}
		
	}
	}
}
