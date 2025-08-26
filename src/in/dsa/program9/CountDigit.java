package in.dsa.program9;

public class CountDigit {

	public static int countDigits(int n) {
		
		if (n == 0) {
			return 0; // Base case: if n is 0, there are no digits
		} else {
			return 1 + countDigits(n / 10); // Recursive case: count this digit and recurse on the rest
		}
	}

}
