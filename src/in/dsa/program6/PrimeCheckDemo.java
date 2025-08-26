package in.dsa.program6;

public class PrimeCheckDemo {

	public static boolean isPrime(int n, int i) { 
		
		if (n <= 1) {
			return false; // 0 and 1 are not prime numbers
		}
		if (i == 1) {
			return true; // If we reach 1, n is prime
		}
		if (n % i == 0) {
			return false; // If n is divisible by i, it is not prime
		}
		// Recursive call with decremented i
		return isPrime(n, i - 1);
		
	}

}
