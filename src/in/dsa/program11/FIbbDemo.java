package in.dsa.program11;

public class FIbbDemo {

	public static int fib(int n) {
		
		if (n == 0) {
			return 0; // Base case: 0th Fibonacci number is 0
		} else if (n == 1) {
			return 1; // Base case: 1st Fibonacci number is 1
		} else {
			return fib(n - 1) + fib(n - 2); // Recursive case: fib(n) = fib(n-1) + fib(n-2)
		}
	}

}
