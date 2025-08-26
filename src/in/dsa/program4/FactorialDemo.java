package in.dsa.program4;

public class FactorialDemo {

	public static int findFactorial(int number) {
		
		if (number < 0) {
			System.out.println("Factorial is not defined for negative numbers.");
			return -1; // Indicating an error condition
		}
		if (number == 0 || number == 1) {
			return 1; // Base case: factorial of 0 and 1 is 1
		}
		return number * findFactorial(number - 1); // Recursive case
	}

}
