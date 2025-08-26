package in.dsa.program5;

public class ProductCalculatorDemo {

	public static int findProduct(int a, int b) {
		
		if (b == 0) {
			return 0; // Base case: product with zero is zero
		}
		if (b < 0) {
			return -findProduct(a, -b); // Handle negative multiplier
		}
		return a + findProduct(a, b - 1); // Recursive case: a * b = a + (a * (b - 1))
		
	}

}
