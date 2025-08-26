package in.dsa.program8;

public class ReverseOfNumberDemo {

	public static int reverse(int n , int len) {
		
		if (n < 10) {
			return n; // Base case: if n is a single digit, return it
	
		} else {
			 return (int) ((n % 10) * Math.pow(10, len-1) + reverse(n / 10, --len));
		}
		
	}	

}
