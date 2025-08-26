package in.dsa.program12;

public class LCMDemo {

	static int lcm = 1; // Static variable to keep track of the current LCM candidate
	
	public static int lcm(int a, int b) {

		
		if (a == 0 || b == 0) {
			return 0; // LCM is undefined for zero
		}
		if(lcm % a == 0 && lcm % b == 0) {
			
			return lcm;
		}
		lcm++;
		
		lcm(a, b); // Recursive call to check the next number
		
		return lcm;

	}

}
