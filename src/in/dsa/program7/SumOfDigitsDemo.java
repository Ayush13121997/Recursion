package in.dsa.program7;

public class SumOfDigitsDemo {

	public static int  sumOfDigits(int n) {
	
		if(n < 10) {
			return n; // Base case: if n is a single digit, return it
		}
		else {
			return n % 10 + sumOfDigits(n / 10); // Recursive case: add last digit and call function on the rest
			
		}
	
	}

}
