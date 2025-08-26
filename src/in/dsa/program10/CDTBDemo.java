package in.dsa.program10;

public class CDTBDemo {

	public static int convertToBinary(int n) {
		
		if (n == 0) {
			return 0; 
		} else if (n == 1) {
			return 1; 
		} else {
			return (n % 2) + (10 * convertToBinary(n / 2)); 
		}
	}

}
