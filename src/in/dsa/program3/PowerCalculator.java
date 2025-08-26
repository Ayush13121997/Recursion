package in.dsa.program3;

public class PowerCalculator {

	public static int calculatePower(int a, int b) {
		
		if (b < 0) {
			throw new IllegalArgumentException("Exponent must be non-negative");
		}
		if (b == 0) {
			return 1; // Base case: a^0 = 1
		}
		if (b == 1) {
			return a; // Base case: a^1 = a
		}
		return a * calculatePower(a, b - 1); // Recursive case: a^b = a * a^(b-1)
	}

}
