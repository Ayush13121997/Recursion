package in.dsa.program2;

public class SumNaturalNumbersDemo {

	public static int calculateSum(int n) {
		
		if (n <= 0) {
			return 0; // Base case: if n is less than or equal to 0, return 0
		}
		return n + calculateSum(n - 1); // Recursive call: add n to the sum of natural numbers up to n-1
	}

}
