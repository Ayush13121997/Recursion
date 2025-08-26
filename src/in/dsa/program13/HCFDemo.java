package in.dsa.program13;

public class HCFDemo {

	public static int hcf(int a, int b) {
		
		
		if (b == 0) {
			return a; // Base case: if b is 0, return a as the HCF
		}
		return hcf(b, a % b); // Recursive call with b and the remainder of a divided by b
	}

}
