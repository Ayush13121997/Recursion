package in.dsa.program1;

public class Demo {

	public static void printNaturalNumbers(int n) {
		
		if (n < 1) {
			
			return; // Base case: if n is less than 1, do nothing
		}
		
		printNaturalNumbers(n - 1); // Recursive call with n-1
		System.out.print(n + " "); // Print the current number after the recursive call

	}

}
